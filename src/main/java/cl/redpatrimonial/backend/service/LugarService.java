package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.EstadoLugarRequest;
import cl.redpatrimonial.backend.dto.LugarRequest;
import cl.redpatrimonial.backend.dto.LugarResponse;
import cl.redpatrimonial.backend.exception.ConflictoException;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.LugarMapper;
import cl.redpatrimonial.backend.model.Lugar;
import cl.redpatrimonial.backend.repository.EventoRepository;
import cl.redpatrimonial.backend.repository.LugarRepository;
import cl.redpatrimonial.backend.repository.RutaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LugarService {

    private final LugarRepository lugarRepository;
    private final EventoRepository eventoRepository;
    private final RutaRepository rutaRepository;
    private final LugarMapper lugarMapper;

    @Transactional(readOnly = true)
    public List<LugarResponse> listar(String buscar) {
        if (buscar == null || buscar.isBlank()) {
            return lugarMapper.toResponseList(lugarRepository.findAll());
        }
        String texto = buscar.trim();
        return lugarMapper.toResponseList(
                lugarRepository.findByNombreContainingIgnoreCaseOrComunaContainingIgnoreCase(texto, texto));
    }

    @Transactional(readOnly = true)
    public LugarResponse buscarPorId(Long id) {
        return lugarMapper.toResponse(buscarEntidad(id));
    }

    @Transactional
    public LugarResponse crear(LugarRequest request) {
        Lugar lugar = lugarMapper.toModel(request);
        lugar.setEstado(lugar.isAbierto() ? "Abierto" : "Cerrado");
        return lugarMapper.toResponse(lugarRepository.save(lugar));
    }

    @Transactional
    public LugarResponse actualizar(Long id, LugarRequest request) {
        Lugar lugar = buscarEntidad(id);
        lugarMapper.actualizar(request, lugar);
        // si el PUT cambia "abierto", el estado se mantiene coherente
        if (!lugar.isAbierto()) {
            lugar.setEstado("Cerrado");
        } else if (lugar.getEstado() == null || "Cerrado".equals(lugar.getEstado())) {
            lugar.setEstado("Abierto");
        }
        return lugarMapper.toResponse(lugarRepository.save(lugar));
    }

    // EL ENCARGADO CAMBIA EL ESTADO DE SU RECINTO (Abierto, Cerrado o En celebración)
    @Transactional
    public LugarResponse cambiarEstado(Long id, EstadoLugarRequest request) {
        Lugar lugar = buscarEntidad(id);
        lugar.setEstado(request.getEstado());
        lugar.setAbierto(!"Cerrado".equals(request.getEstado()));
        return lugarMapper.toResponse(lugarRepository.save(lugar));
    }

    @Transactional
    public void eliminar(Long id) {
        Lugar lugar = buscarEntidad(id);
        if (eventoRepository.existsByLugarId(id)) {
            throw new ConflictoException("No se puede eliminar el lugar " + id + " porque tiene eventos asociados");
        }
        if (rutaRepository.existsByParadasId(id)) {
            throw new ConflictoException("No se puede eliminar el lugar " + id + " porque forma parte de una ruta");
        }
        lugarRepository.delete(lugar);
    }

    public Lugar buscarEntidad(Long id) {
        return lugarRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("el lugar", id));
    }
}

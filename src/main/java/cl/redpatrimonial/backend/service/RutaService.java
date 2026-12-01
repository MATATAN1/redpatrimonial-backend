package cl.redpatrimonial.backend.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.RutaRequest;
import cl.redpatrimonial.backend.dto.RutaResponse;
import cl.redpatrimonial.backend.exception.DatoInvalidoException;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.RutaMapper;
import cl.redpatrimonial.backend.model.Lugar;
import cl.redpatrimonial.backend.model.Ruta;
import cl.redpatrimonial.backend.repository.LugarRepository;
import cl.redpatrimonial.backend.repository.RutaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RutaService {

    public static final int VISITA_MIN = 30;
    public static final int TRASLADO_MIN = 15;
    public static final double KM_POR_TRAMO = 1.8;

    private final RutaRepository rutaRepository;
    private final LugarRepository lugarRepository;
    private final RutaMapper rutaMapper;

    @Transactional(readOnly = true)
    public List<RutaResponse> listar() {
        return rutaRepository.findAll().stream().map(this::aRespuesta).toList();
    }

    @Transactional(readOnly = true)
    public RutaResponse buscarPorId(Long id) {
        return aRespuesta(buscarEntidad(id));
    }

    @Transactional
    public RutaResponse crear(RutaRequest request) {
        Ruta ruta = rutaMapper.toModel(request);
        ruta.setNombre(request.getNombre().trim());
        ruta.getParadas().addAll(obtenerParadas(request.getParadas()));
        return aRespuesta(rutaRepository.save(ruta));
    }

    @Transactional
    public RutaResponse actualizar(Long id, RutaRequest request) {
        Ruta ruta = buscarEntidad(id);
        List<Lugar> paradas = obtenerParadas(request.getParadas());
        ruta.setNombre(request.getNombre().trim());
        ruta.setGuia(request.isGuia());
        ruta.getParadas().clear();
        ruta.getParadas().addAll(paradas);
        return aRespuesta(rutaRepository.save(ruta));
    }

    @Transactional
    public void eliminar(Long id) {
        rutaRepository.delete(buscarEntidad(id));
    }

    public int calcularMinutos(int cantidadParadas) {
        if (cantidadParadas == 0) {
            return 0;
        }
        return cantidadParadas * VISITA_MIN + (cantidadParadas - 1) * TRASLADO_MIN;
    }

    public double calcularKm(int cantidadParadas) {
        if (cantidadParadas <= 1) {
            return 0;
        }
        return Math.round((cantidadParadas - 1) * KM_POR_TRAMO * 10) / 10.0;
    }

    private List<Lugar> obtenerParadas(List<Long> ids) {
        if (ids.contains(null)) {
            throw new DatoInvalidoException("Las paradas no pueden ser nulas");
        }
        if (new HashSet<>(ids).size() != ids.size()) {
            throw new DatoInvalidoException("Una ruta no puede repetir paradas");
        }
        List<Lugar> lugares = new ArrayList<>();
        List<Long> inexistentes = new ArrayList<>();
        for (Long id : ids) {
            lugarRepository.findById(id).ifPresentOrElse(lugares::add, () -> inexistentes.add(id));
        }
        if (!inexistentes.isEmpty()) {
            throw new DatoInvalidoException("No existen los lugares: " + inexistentes);
        }
        return lugares;
    }

    private RutaResponse aRespuesta(Ruta ruta) {
        RutaResponse respuesta = rutaMapper.toResponse(ruta);
        int cantidad = ruta.getParadas().size();
        respuesta.setMinutosEstimados(calcularMinutos(cantidad));
        respuesta.setKmEstimados(calcularKm(cantidad));
        return respuesta;
    }

    private Ruta buscarEntidad(Long id) {
        return rutaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("la ruta", id));
    }
}

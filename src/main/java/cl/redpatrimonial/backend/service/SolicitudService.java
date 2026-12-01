package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.EstadoRequest;
import cl.redpatrimonial.backend.dto.SolicitudRequest;
import cl.redpatrimonial.backend.dto.SolicitudResponse;
import cl.redpatrimonial.backend.exception.ConflictoException;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.SolicitudMapper;
import cl.redpatrimonial.backend.model.Solicitud;
import cl.redpatrimonial.backend.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final SolicitudMapper solicitudMapper;

    @Transactional(readOnly = true)
    public List<SolicitudResponse> listar(String estado) {
        if (estado == null || estado.isBlank()) {
            return solicitudMapper.toResponseList(solicitudRepository.findAll());
        }
        return solicitudMapper.toResponseList(solicitudRepository.findByEstado(estado.trim()));
    }

    @Transactional(readOnly = true)
    public SolicitudResponse buscarPorId(Long id) {
        return solicitudMapper.toResponse(buscarEntidad(id));
    }

    @Transactional
    public SolicitudResponse crear(SolicitudRequest request) {
        Solicitud solicitud = solicitudMapper.toModel(request);
        solicitud.setEstado("Pendiente");
        return solicitudMapper.toResponse(solicitudRepository.save(solicitud));
    }

    @Transactional
    public SolicitudResponse cambiarEstado(Long id, EstadoRequest request) {
        Solicitud solicitud = buscarEntidad(id);
        if (!"Pendiente".equals(solicitud.getEstado())) {
            throw new ConflictoException("La solicitud " + id + " ya fue respondida (" + solicitud.getEstado() + ")");
        }
        solicitud.setEstado(request.getEstado());
        return solicitudMapper.toResponse(solicitudRepository.save(solicitud));
    }

    @Transactional
    public void eliminar(Long id) {
        solicitudRepository.delete(buscarEntidad(id));
    }

    public Solicitud buscarEntidad(Long id) {
        return solicitudRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("la solicitud", id));
    }
}

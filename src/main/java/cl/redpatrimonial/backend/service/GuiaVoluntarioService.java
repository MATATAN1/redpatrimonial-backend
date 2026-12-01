package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.GuiaVoluntarioRequest;
import cl.redpatrimonial.backend.dto.GuiaVoluntarioResponse;
import cl.redpatrimonial.backend.exception.ConflictoException;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.GuiaVoluntarioMapper;
import cl.redpatrimonial.backend.model.GuiaVoluntario;
import cl.redpatrimonial.backend.model.Solicitud;
import cl.redpatrimonial.backend.repository.GuiaVoluntarioRepository;
import cl.redpatrimonial.backend.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuiaVoluntarioService {

    private final GuiaVoluntarioRepository guiaVoluntarioRepository;
    private final SolicitudRepository solicitudRepository;
    private final SolicitudService solicitudService;
    private final GuiaVoluntarioMapper guiaVoluntarioMapper;

    @Transactional(readOnly = true)
    public List<GuiaVoluntarioResponse> listar() {
        return guiaVoluntarioMapper.toResponseList(guiaVoluntarioRepository.findAll());
    }

    @Transactional(readOnly = true)
    public GuiaVoluntarioResponse buscarPorId(Long id) {
        return guiaVoluntarioMapper.toResponse(buscarEntidad(id));
    }

    @Transactional
    public GuiaVoluntarioResponse crear(GuiaVoluntarioRequest request) {
        String codigo = request.getCodigo().trim().toUpperCase();
        if (guiaVoluntarioRepository.existsByCodigo(codigo)) {
            throw new ConflictoException("Ya existe un guía voluntario con el código " + codigo);
        }
        GuiaVoluntario guia = guiaVoluntarioMapper.toModel(request);
        guia.setCodigo(codigo);
        return guiaVoluntarioMapper.toResponse(guiaVoluntarioRepository.save(guia));
    }

    @Transactional
    public GuiaVoluntarioResponse actualizar(Long id, GuiaVoluntarioRequest request) {
        GuiaVoluntario guia = buscarEntidad(id);
        String codigo = request.getCodigo().trim().toUpperCase();
        if (!codigo.equals(guia.getCodigo()) && guiaVoluntarioRepository.existsByCodigo(codigo)) {
            throw new ConflictoException("Ya existe un guía voluntario con el código " + codigo);
        }
        guiaVoluntarioMapper.actualizar(request, guia);
        guia.setCodigo(codigo);
        return guiaVoluntarioMapper.toResponse(guiaVoluntarioRepository.save(guia));
    }

    @Transactional
    public GuiaVoluntarioResponse asignar(Long idGuia, Long idSolicitud) {
        GuiaVoluntario guia = buscarEntidad(idGuia);
        Solicitud solicitud = solicitudService.buscarEntidad(idSolicitud);
        if (!"Disponible".equals(guia.getEstado())) {
            throw new ConflictoException("El guía " + guia.getCodigo() + " no está disponible");
        }
        if (!"Aceptada".equals(solicitud.getEstado())) {
            throw new ConflictoException("Solo se puede asignar un guía a una solicitud aceptada");
        }
        guia.setEstado("Asignado");
        guia.setDetalle("Asignado: " + solicitud.getFecha().toLowerCase());
        solicitud.setEstado("Con guía");
        solicitudRepository.save(solicitud);
        return guiaVoluntarioMapper.toResponse(guiaVoluntarioRepository.save(guia));
    }

    @Transactional
    public void eliminar(Long id) {
        guiaVoluntarioRepository.delete(buscarEntidad(id));
    }

    private GuiaVoluntario buscarEntidad(Long id) {
        return guiaVoluntarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("el guía voluntario", id));
    }
}

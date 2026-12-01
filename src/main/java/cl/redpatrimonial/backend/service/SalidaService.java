package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.SalidaRequest;
import cl.redpatrimonial.backend.dto.SalidaResponse;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.SalidaMapper;
import cl.redpatrimonial.backend.model.Salida;
import cl.redpatrimonial.backend.model.Solicitud;
import cl.redpatrimonial.backend.repository.SalidaRepository;
import cl.redpatrimonial.backend.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SalidaService {

    private final SalidaRepository salidaRepository;
    private final SolicitudRepository solicitudRepository;
    private final SalidaMapper salidaMapper;

    @Transactional(readOnly = true)
    public List<SalidaResponse> listar() {
        return salidaMapper.toResponseList(salidaRepository.findAll());
    }

    @Transactional(readOnly = true)
    public SalidaResponse buscarPorId(Long id) {
        return salidaMapper.toResponse(buscarEntidad(id));
    }

    @Transactional
    public SalidaResponse crear(SalidaRequest request) {
        Salida salida = salidaMapper.toModel(request);
        salida.setEstado(request.isGuia() ? "Esperando guía" : "Pendiente");
        salida.setProgreso(0.3);
        salida.setDetalle("Esperando confirmación de los recintos");
        Salida guardada = salidaRepository.save(salida);

        solicitudRepository.save(Solicitud.builder()
                .colegio(request.getEstablecimiento())
                .estudiantes(request.getEstudiantes())
                .fecha(request.getFecha())
                .hora(request.getHora())
                .ruta(request.getRuta())
                .estado("Pendiente")
                .build());

        return salidaMapper.toResponse(guardada);
    }

    @Transactional
    public void eliminar(Long id) {
        salidaRepository.delete(buscarEntidad(id));
    }

    private Salida buscarEntidad(Long id) {
        return salidaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("la salida", id));
    }
}

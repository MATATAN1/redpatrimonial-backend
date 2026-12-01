package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.GuiaRequest;
import cl.redpatrimonial.backend.dto.GuiaResponse;
import cl.redpatrimonial.backend.exception.ConflictoException;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.GuiaMapper;
import cl.redpatrimonial.backend.model.Guia;
import cl.redpatrimonial.backend.repository.GuiaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuiaService {

    private final GuiaRepository guiaRepository;
    private final GuiaMapper guiaMapper;

    @Transactional(readOnly = true)
    public List<GuiaResponse> listar() {
        return guiaMapper.toResponseList(guiaRepository.findAll());
    }

    @Transactional(readOnly = true)
    public GuiaResponse buscarPorId(Long id) {
        return guiaMapper.toResponse(buscarEntidad(id));
    }

    @Transactional(readOnly = true)
    public GuiaResponse buscarPorCodigo(String codigo) {
        Guia guia = guiaRepository.findByCodigo(normalizarCodigo(codigo))
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un guía con el código " + codigo));
        return guiaMapper.toResponse(guia);
    }

    @Transactional
    public GuiaResponse crear(GuiaRequest request) {
        String codigo = normalizarCodigo(request.getCodigo());
        if (guiaRepository.existsByCodigo(codigo)) {
            throw new ConflictoException("Ya existe un guía con el código " + codigo);
        }
        Guia guia = guiaMapper.toModel(request);
        guia.setCodigo(codigo);
        return guiaMapper.toResponse(guiaRepository.save(guia));
    }

    @Transactional
    public GuiaResponse actualizar(Long id, GuiaRequest request) {
        Guia guia = buscarEntidad(id);
        String codigo = normalizarCodigo(request.getCodigo());
        if (!codigo.equals(guia.getCodigo()) && guiaRepository.existsByCodigo(codigo)) {
            throw new ConflictoException("Ya existe un guía con el código " + codigo);
        }
        guiaMapper.actualizar(request, guia);
        guia.setCodigo(codigo);
        return guiaMapper.toResponse(guiaRepository.save(guia));
    }

    @Transactional
    public void eliminar(Long id) {
        guiaRepository.delete(buscarEntidad(id));
    }

    private Guia buscarEntidad(Long id) {
        return guiaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("el guía", id));
    }

    private String normalizarCodigo(String codigo) {
        return codigo.trim().toUpperCase();
    }
}

package cl.redpatrimonial.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.AvisoRequest;
import cl.redpatrimonial.backend.dto.AvisoResponse;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.AvisoMapper;
import cl.redpatrimonial.backend.model.Aviso;
import cl.redpatrimonial.backend.repository.AvisoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AvisoService {

    private final AvisoRepository avisoRepository;
    private final LugarService lugarService;
    private final AvisoMapper avisoMapper;

    @Transactional(readOnly = true)
    public List<AvisoResponse> listar() {
        return avisoMapper.toResponseList(avisoRepository.findAllByOrderByFechaDesc());
    }

    @Transactional
    public AvisoResponse crear(AvisoRequest request) {
        Aviso aviso = avisoMapper.toModel(request);
        aviso.setTexto(request.getTexto().trim());
        aviso.setFecha(LocalDateTime.now());
        aviso.setLugar(lugarService.buscarEntidad(request.getLugarId()));
        return avisoMapper.toResponse(avisoRepository.save(aviso));
    }

    @Transactional
    public void eliminar(Long id) {
        Aviso aviso = avisoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("el aviso", id));
        avisoRepository.delete(aviso);
    }
}

package cl.redpatrimonial.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.redpatrimonial.backend.dto.EventoRequest;
import cl.redpatrimonial.backend.dto.EventoResponse;
import cl.redpatrimonial.backend.exception.RecursoNoEncontradoException;
import cl.redpatrimonial.backend.mapper.EventoMapper;
import cl.redpatrimonial.backend.model.Evento;
import cl.redpatrimonial.backend.repository.EventoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository eventoRepository;
    private final LugarService lugarService;
    private final EventoMapper eventoMapper;

    @Transactional(readOnly = true)
    public List<EventoResponse> listar() {
        return eventoMapper.toResponseList(eventoRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<EventoResponse> listarPorLugar(Long lugarId) {
        lugarService.buscarEntidad(lugarId);
        return eventoMapper.toResponseList(eventoRepository.findByLugarId(lugarId));
    }

    @Transactional(readOnly = true)
    public EventoResponse buscarPorId(Long id) {
        return eventoMapper.toResponse(buscarEntidad(id));
    }

    @Transactional
    public EventoResponse crear(EventoRequest request) {
        Evento evento = eventoMapper.toModel(request);
        evento.setLugar(lugarService.buscarEntidad(request.getLugarId()));
        return eventoMapper.toResponse(eventoRepository.save(evento));
    }

    @Transactional
    public EventoResponse actualizar(Long id, EventoRequest request) {
        Evento evento = buscarEntidad(id);
        eventoMapper.actualizar(request, evento);
        evento.setLugar(lugarService.buscarEntidad(request.getLugarId()));
        return eventoMapper.toResponse(eventoRepository.save(evento));
    }

    @Transactional
    public void eliminar(Long id) {
        eventoRepository.delete(buscarEntidad(id));
    }

    private Evento buscarEntidad(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("el evento", id));
    }
}

package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import cl.redpatrimonial.backend.dto.EventoRequest;
import cl.redpatrimonial.backend.dto.EventoResponse;
import cl.redpatrimonial.backend.model.Evento;
import cl.redpatrimonial.backend.model.Lugar;

@Mapper(componentModel = "spring")
public interface EventoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lugar", ignore = true)
    Evento toModel(EventoRequest request);

    @Mapping(target = "lugar", source = "lugar", qualifiedByName = "nombreLugar")
    @Mapping(target = "lugarId", source = "lugar.id")
    EventoResponse toResponse(Evento evento);

    List<EventoResponse> toResponseList(List<Evento> eventos);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lugar", ignore = true)
    void actualizar(EventoRequest request, @MappingTarget Evento evento);

    @Named("nombreLugar")
    default String nombreLugar(Lugar lugar) {
        return lugar.getNombre() + " · " + lugar.getComuna();
    }
}

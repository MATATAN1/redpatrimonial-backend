package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import cl.redpatrimonial.backend.dto.SolicitudRequest;
import cl.redpatrimonial.backend.dto.SolicitudResponse;
import cl.redpatrimonial.backend.model.Solicitud;

@Mapper(componentModel = "spring")
public interface SolicitudMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    Solicitud toModel(SolicitudRequest request);

    SolicitudResponse toResponse(Solicitud solicitud);

    List<SolicitudResponse> toResponseList(List<Solicitud> solicitudes);
}

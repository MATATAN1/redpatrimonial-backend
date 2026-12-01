package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import cl.redpatrimonial.backend.dto.SalidaRequest;
import cl.redpatrimonial.backend.dto.SalidaResponse;
import cl.redpatrimonial.backend.model.Salida;

@Mapper(componentModel = "spring")
public interface SalidaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "progreso", ignore = true)
    @Mapping(target = "detalle", ignore = true)
    Salida toModel(SalidaRequest request);

    SalidaResponse toResponse(Salida salida);

    List<SalidaResponse> toResponseList(List<Salida> salidas);
}

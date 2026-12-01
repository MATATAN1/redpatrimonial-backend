package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import cl.redpatrimonial.backend.dto.GuiaRequest;
import cl.redpatrimonial.backend.dto.GuiaResponse;
import cl.redpatrimonial.backend.model.Guia;

@Mapper(componentModel = "spring")
public interface GuiaMapper {

    @Mapping(target = "id", ignore = true)
    Guia toModel(GuiaRequest request);

    GuiaResponse toResponse(Guia guia);

    List<GuiaResponse> toResponseList(List<Guia> guias);

    @Mapping(target = "id", ignore = true)
    void actualizar(GuiaRequest request, @MappingTarget Guia guia);
}

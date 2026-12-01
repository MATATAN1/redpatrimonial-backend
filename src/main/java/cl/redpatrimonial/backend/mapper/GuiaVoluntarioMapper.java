package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import cl.redpatrimonial.backend.dto.GuiaVoluntarioRequest;
import cl.redpatrimonial.backend.dto.GuiaVoluntarioResponse;
import cl.redpatrimonial.backend.model.GuiaVoluntario;

@Mapper(componentModel = "spring")
public interface GuiaVoluntarioMapper {

    @Mapping(target = "id", ignore = true)
    GuiaVoluntario toModel(GuiaVoluntarioRequest request);

    GuiaVoluntarioResponse toResponse(GuiaVoluntario guia);

    List<GuiaVoluntarioResponse> toResponseList(List<GuiaVoluntario> guias);

    @Mapping(target = "id", ignore = true)
    void actualizar(GuiaVoluntarioRequest request, @MappingTarget GuiaVoluntario guia);
}

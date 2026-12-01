package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import cl.redpatrimonial.backend.dto.LugarRequest;
import cl.redpatrimonial.backend.dto.LugarResponse;
import cl.redpatrimonial.backend.model.Lugar;

@Mapper(componentModel = "spring")
public interface LugarMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    Lugar toModel(LugarRequest request);

    LugarResponse toResponse(Lugar lugar);

    List<LugarResponse> toResponseList(List<Lugar> lugares);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    void actualizar(LugarRequest request, @MappingTarget Lugar lugar);
}

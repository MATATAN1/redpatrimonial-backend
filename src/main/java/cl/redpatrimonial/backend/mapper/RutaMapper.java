package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import cl.redpatrimonial.backend.dto.RutaRequest;
import cl.redpatrimonial.backend.dto.RutaResponse;
import cl.redpatrimonial.backend.model.Lugar;
import cl.redpatrimonial.backend.model.Ruta;

@Mapper(componentModel = "spring")
public interface RutaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "paradas", ignore = true)
    Ruta toModel(RutaRequest request);

    @Mapping(target = "paradas", source = "paradas", qualifiedByName = "idsParadas")
    @Mapping(target = "nombresParadas", source = "paradas", qualifiedByName = "nombresParadas")
    @Mapping(target = "minutosEstimados", ignore = true)
    @Mapping(target = "kmEstimados", ignore = true)
    RutaResponse toResponse(Ruta ruta);

    @Named("idsParadas")
    default List<Long> idsParadas(List<Lugar> paradas) {
        return paradas.stream().map(Lugar::getId).toList();
    }

    @Named("nombresParadas")
    default List<String> nombresParadas(List<Lugar> paradas) {
        return paradas.stream().map(Lugar::getNombre).toList();
    }
}

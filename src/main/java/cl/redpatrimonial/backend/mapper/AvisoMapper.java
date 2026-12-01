package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import cl.redpatrimonial.backend.dto.AvisoRequest;
import cl.redpatrimonial.backend.dto.AvisoResponse;
import cl.redpatrimonial.backend.model.Aviso;

@Mapper(componentModel = "spring")
public interface AvisoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "lugar", ignore = true)
    Aviso toModel(AvisoRequest request);

    @Mapping(target = "lugar", source = "lugar.nombre")
    @Mapping(target = "lugarId", source = "lugar.id")
    @Mapping(target = "fecha", source = "fecha", dateFormat = "dd-MM-yyyy HH:mm")
    AvisoResponse toResponse(Aviso aviso);

    List<AvisoResponse> toResponseList(List<Aviso> avisos);
}

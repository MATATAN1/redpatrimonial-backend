package cl.redpatrimonial.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import cl.redpatrimonial.backend.dto.RegistroRequest;
import cl.redpatrimonial.backend.dto.UsuarioResponse;
import cl.redpatrimonial.backend.model.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lugar", ignore = true)
    Usuario toModel(RegistroRequest request);

    @Mapping(target = "lugarId", source = "lugar.id")
    UsuarioResponse toResponse(Usuario usuario);

    List<UsuarioResponse> toResponseList(List<Usuario> usuarios);
}

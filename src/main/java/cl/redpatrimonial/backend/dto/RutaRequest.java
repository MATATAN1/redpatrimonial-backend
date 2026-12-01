package cl.redpatrimonial.backend.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RutaRequest {

    @NotBlank(message = "El nombre de la ruta es obligatorio")
    @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")
    private String nombre;

    @NotNull(message = "Las paradas son obligatorias")
    @Size(min = 2, message = "La ruta debe tener al menos 2 paradas")
    private List<Long> paradas;

    private boolean guia;
}

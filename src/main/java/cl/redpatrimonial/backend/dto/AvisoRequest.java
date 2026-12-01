package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AvisoRequest {

    @NotBlank(message = "El texto del aviso es obligatorio")
    @Size(max = 300, message = "El aviso no puede superar los 300 caracteres")
    private String texto;

    @NotNull(message = "El lugar es obligatorio")
    @Positive(message = "El id del lugar debe ser positivo")
    private Long lugarId;
}

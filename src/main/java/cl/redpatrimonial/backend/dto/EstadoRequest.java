package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class EstadoRequest {

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "Aceptada|Rechazada", message = "El estado debe ser Aceptada o Rechazada")
    private String estado;
}

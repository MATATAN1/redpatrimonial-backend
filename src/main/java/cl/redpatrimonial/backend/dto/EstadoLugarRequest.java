package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class EstadoLugarRequest {

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "Abierto|Cerrado|En celebración",
            message = "El estado debe ser Abierto, Cerrado o En celebración")
    private String estado;
}

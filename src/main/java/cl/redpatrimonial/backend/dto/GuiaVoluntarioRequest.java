package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GuiaVoluntarioRequest {

    @NotBlank(message = "El código es obligatorio")
    @Size(max = 10, message = "El código no puede superar los 10 caracteres")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String detalle;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "Disponible|Asignado|No disponible", message = "El estado debe ser Disponible, Asignado o No disponible")
    private String estado;
}

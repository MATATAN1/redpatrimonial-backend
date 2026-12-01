package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GuiaRequest {

    @NotBlank(message = "El código es obligatorio")
    @Pattern(regexp = "(?i)GUIA-\\d{3}", message = "El código debe tener el formato GUIA-000")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")
    private String nombre;

    @Size(max = 500, message = "La función no puede superar los 500 caracteres")
    private String funcion;

    private String rango;

    private String recinto;
}

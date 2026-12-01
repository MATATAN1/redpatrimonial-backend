package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SolicitudRequest {

    @NotBlank(message = "El colegio es obligatorio")
    private String colegio;

    @Min(value = 1, message = "Debe haber al menos 1 estudiante")
    private int estudiantes;

    @NotBlank(message = "La fecha es obligatoria")
    private String fecha;

    @NotBlank(message = "La hora es obligatoria")
    private String hora;

    @NotBlank(message = "La ruta es obligatoria")
    private String ruta;
}

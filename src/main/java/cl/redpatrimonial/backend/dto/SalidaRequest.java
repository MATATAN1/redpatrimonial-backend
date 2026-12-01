package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SalidaRequest {

    @NotBlank(message = "La ruta es obligatoria")
    private String ruta;

    @NotBlank(message = "El establecimiento es obligatorio")
    @Size(max = 120, message = "El establecimiento no puede superar los 120 caracteres")
    private String establecimiento;

    @NotBlank(message = "La fecha es obligatoria")
    private String fecha;

    @NotBlank(message = "La hora es obligatoria")
    private String hora;

    @Min(value = 1, message = "Debe haber al menos 1 estudiante")
    private int estudiantes;

    private String nivel;

    @Size(max = 500, message = "La accesibilidad no puede superar los 500 caracteres")
    private String accesibilidad;

    private boolean guia;
}

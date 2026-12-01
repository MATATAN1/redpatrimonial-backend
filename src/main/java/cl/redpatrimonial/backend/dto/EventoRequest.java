package cl.redpatrimonial.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EventoRequest {

    @NotBlank(message = "La fecha es obligatoria")
    private String fecha;

    @Size(max = 2, message = "El día debe tener como máximo 2 caracteres")
    private String dia;

    @Size(max = 3, message = "El mes debe tener como máximo 3 caracteres")
    private String mes;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 120, message = "El título no puede superar los 120 caracteres")
    private String titulo;

    private String hora;

    private String distancia;

    @NotNull(message = "El lugar es obligatorio")
    @Positive(message = "El id del lugar debe ser positivo")
    private Long lugarId;
}

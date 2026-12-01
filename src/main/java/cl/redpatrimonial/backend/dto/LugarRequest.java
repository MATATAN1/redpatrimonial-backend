package cl.redpatrimonial.backend.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LugarRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre no puede superar los 120 caracteres")
    private String nombre;

    @NotBlank(message = "La comuna es obligatoria")
    private String comuna;

    private String direccion;

    private boolean abierto = true;

    private String resumenHorario;

    @Size(max = 1000, message = "La historia no puede superar los 1000 caracteres")
    private String historia;

    @Pattern(regexp = "\\d{4}", message = "El año debe tener 4 dígitos")
    private String anio;

    private String estilo;

    private List<String> horarios = new ArrayList<>();

    private List<String> guias = new ArrayList<>();
}

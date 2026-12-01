package cl.redpatrimonial.backend.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LugarResponse {
    private Long id;
    private String nombre;
    private String comuna;
    private String direccion;
    private boolean abierto;
    private String estado;
    private String resumenHorario;
    private String historia;
    private String anio;
    private String estilo;
    private List<String> horarios;
    private List<String> guias;
}

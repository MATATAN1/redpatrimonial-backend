package cl.redpatrimonial.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuiaResponse {
    private Long id;
    private String codigo;
    private String nombre;
    private String funcion;
    private String rango;
    private String recinto;
}

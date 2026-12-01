package cl.redpatrimonial.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuiaVoluntarioResponse {
    private Long id;
    private String codigo;
    private String nombre;
    private String detalle;
    private String estado;
}

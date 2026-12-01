package cl.redpatrimonial.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudResponse {
    private Long id;
    private String colegio;
    private int estudiantes;
    private String fecha;
    private String hora;
    private String ruta;
    private String estado;
}

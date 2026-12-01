package cl.redpatrimonial.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalidaResponse {
    private Long id;
    private String ruta;
    private String establecimiento;
    private String fecha;
    private String hora;
    private int estudiantes;
    private String nivel;
    private String accesibilidad;
    private boolean guia;
    private String estado;
    private double progreso;
    private String detalle;
}

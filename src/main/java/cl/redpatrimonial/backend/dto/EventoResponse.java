package cl.redpatrimonial.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventoResponse {
    private Long id;
    private String fecha;
    private String dia;
    private String mes;
    private String titulo;
    private String lugar;
    private Long lugarId;
    private String hora;
    private String distancia;
}

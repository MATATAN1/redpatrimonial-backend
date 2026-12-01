package cl.redpatrimonial.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AvisoResponse {
    private Long id;
    private String texto;
    private String lugar;
    private Long lugarId;
    private String fecha;
}

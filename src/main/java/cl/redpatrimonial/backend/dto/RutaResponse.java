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
public class RutaResponse {
    private Long id;
    private String nombre;
    private List<Long> paradas;
    private List<String> nombresParadas;
    private boolean guia;
    private int minutosEstimados;
    private double kmEstimados;
}

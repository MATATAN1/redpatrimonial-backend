package cl.redpatrimonial.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "salida")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Salida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String ruta;

    @Column(nullable = false, length = 120)
    private String establecimiento;

    @Column(nullable = false, length = 30)
    private String fecha;

    @Column(length = 10)
    private String hora;

    private int estudiantes;

    @Column(length = 40)
    private String nivel;

    @Column(length = 500)
    private String accesibilidad;

    private boolean guia;

    @Column(nullable = false, length = 30)
    private String estado;

    private double progreso;

    private String detalle;
}

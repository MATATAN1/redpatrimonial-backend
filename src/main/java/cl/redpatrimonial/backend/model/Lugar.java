package cl.redpatrimonial.backend.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lugar")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lugar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 60)
    private String comuna;

    private String direccion;

    private boolean abierto;

    // Abierto, Cerrado o En celebración (lo cambia el encargado del recinto)
    @Column(length = 20)
    private String estado;

    private String resumenHorario;

    @Column(length = 1000)
    private String historia;

    @Column(length = 4)
    private String anio;

    private String estilo;

    @Builder.Default
    @ElementCollection
    @CollectionTable(name = "lugar_horario", joinColumns = @JoinColumn(name = "lugar_id"))
    @OrderColumn(name = "orden")
    @Column(name = "horario")
    private List<String> horarios = new ArrayList<>();

    @Builder.Default
    @ElementCollection
    @CollectionTable(name = "lugar_guia", joinColumns = @JoinColumn(name = "lugar_id"))
    @OrderColumn(name = "orden")
    @Column(name = "guia")
    private List<String> guias = new ArrayList<>();
}

package es.udemy.flormancha.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "instrumentos")
public class Instrumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; // Ej: "Requinto", "Clarinete Bajo", "Flauta", "Flautín"

    @ManyToOne
    @JoinColumn(name = "tipo_instrumento_id")
    private TipoInstrumento tipoInstrumento;


}


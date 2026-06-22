package es.udemy.flormancha.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="tipos_instrumento")
public class TipoInstrumento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre; // Ej: "Clarinetes (Requinto o bajo)", "Trompetas (fliscorno, trompeta o cornetin)

    @ManyToOne
    @JoinColumn(name = "cuerda_id")
    private Cuerda cuerda;

}

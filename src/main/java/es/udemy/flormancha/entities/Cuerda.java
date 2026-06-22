package es.udemy.flormancha.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cuerdas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cuerda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; // Ej: "Madera", "Metal", "Percusión"

    @JsonIgnore
    @OneToMany(mappedBy = "cuerda", cascade = CascadeType.ALL)
    private List<TipoInstrumento> tiposInstrumento = new ArrayList<>();

}

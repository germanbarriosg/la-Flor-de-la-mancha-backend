package es.udemy.flormancha.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.udemy.flormancha.validation.ExistsByUsername;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Data
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto increment
    private Long id;
    private String nombre;
    private String apellidos;

    //@ExistsByUsername
    @NotBlank
    @Column(unique = true, nullable = false)
    private String username;
    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    //Evita la serializacion infinita. Aunque aqui no era necesario.
    @JsonIgnoreProperties({"usuarios", "handler", "hibernateLazyInitialiter"})
    @ManyToMany
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"), //FK tabla intermedia
            inverseJoinColumns = @JoinColumn(name = "role_id"), //FK tabla intermedia
            uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "role_id"})}
    )
    private List<Rol> roles;

    @Transient // No se guarda en la base de datos
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private boolean admin;
    private boolean activo;



    @JoinTable(name = "usuario_instrumento",
            joinColumns = @JoinColumn (name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "instrumento_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "instrumento_id"}))
    @ManyToMany
    private Set<Instrumento> instrumentos;

    private String email;
    private String telefono;
    private String miembroDesde;

    //constructor vacio
    public Usuario() {
        roles = new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id) && Objects.equals(username, usuario.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username);
    }
}

package es.udemy.flormancha.repositories;

import es.udemy.flormancha.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
    boolean existsByUsername(String username); //devuelve true si existe un usuario con el nombre de usuario dado
    Optional<Usuario> findByUsername(String username); //devulve un usuario por su nombre de usuario
}

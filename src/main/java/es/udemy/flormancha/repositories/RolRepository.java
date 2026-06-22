package es.udemy.flormancha.repositories;

import es.udemy.flormancha.entities.Rol;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RolRepository extends CrudRepository<Rol, Long> {
    //Metodo personalizado para buscar un rol por su nombre
    Optional<Rol> findByName(String name);
}

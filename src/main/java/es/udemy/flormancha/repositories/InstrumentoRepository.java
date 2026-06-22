package es.udemy.flormancha.repositories;

import es.udemy.flormancha.entities.Instrumento;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface InstrumentoRepository extends CrudRepository<Instrumento, Long> {

    Optional<Instrumento> findByNombre(String nombre);
}

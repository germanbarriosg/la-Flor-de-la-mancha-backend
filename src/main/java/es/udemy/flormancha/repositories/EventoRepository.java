package es.udemy.flormancha.repositories;

import es.udemy.flormancha.entities.Evento;
import org.springframework.data.repository.CrudRepository;


public interface EventoRepository extends CrudRepository<Evento, Long> {

}

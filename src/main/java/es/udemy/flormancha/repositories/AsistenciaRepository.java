package es.udemy.flormancha.repositories;

import es.udemy.flormancha.entities.Asistencia;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface AsistenciaRepository extends CrudRepository<Asistencia, Long> {

    /**
     * Busca una asistencia por el ID del usuario y el ID del evento
     * @param usuarioId
     * @param eventoId
     * @return Optional con la asistencia encontrada o vacio si no existe
     */
    Optional<Asistencia> findByUsuarioIdAndEventoId(Long usuarioId, Long eventoId);

    /**
     * Busca las asistencias por el ID del evento
     * @param eventoId
     * @return una lista con las asistencias
     */
    List<Asistencia> findByEventoId(Long eventoId);

    /**
     * Busca las asistencias por el ID del user
     * @param usuarioId
     * @return lista con asistencias
     */
    List<Asistencia> findByUsuarioId(Long usuarioId);
}

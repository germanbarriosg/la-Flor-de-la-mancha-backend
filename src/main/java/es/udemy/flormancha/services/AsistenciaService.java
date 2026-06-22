package es.udemy.flormancha.services;

import es.udemy.flormancha.dtos.AsistenciaRequestDTO;
import es.udemy.flormancha.dtos.AsistenciaResponseDTO;

import java.util.List;

public interface AsistenciaService {

    /**
     * Registra la asistencia de un usuario a un evento
     * @param requestDTO
     * @return una respuesta con los datos de la asistencia registrada
     */
    AsistenciaResponseDTO registrarAsistencia(AsistenciaRequestDTO requestDTO);

    /**
     * Total de aistencias a un evento
     * @param eventoId
     * @return lista con numero total de asistencias
     */
    List<AsistenciaResponseDTO> listarAsistenciasPorEvento(Long eventoId);

    /**
     * Idem pero por usuarios
     * @param usuarioId
     * @return
     */
    List<AsistenciaResponseDTO> listarAsistenciasPorUsuario(Long usuarioId);

}

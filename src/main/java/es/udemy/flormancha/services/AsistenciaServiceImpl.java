package es.udemy.flormancha.services;

import es.udemy.flormancha.dtos.AsistenciaRequestDTO;
import es.udemy.flormancha.dtos.AsistenciaResponseDTO;
import es.udemy.flormancha.entities.Asistencia;
import es.udemy.flormancha.entities.EstadoAsistencia;
import es.udemy.flormancha.entities.Evento;
import es.udemy.flormancha.entities.Usuario;
import es.udemy.flormancha.repositories.AsistenciaRepository;
import es.udemy.flormancha.repositories.EventoRepository;
import es.udemy.flormancha.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class AsistenciaServiceImpl implements AsistenciaService {

    @Autowired
    UsuarioRepository usuarioRepository;
    @Autowired
    EventoRepository eventoRepository;
    @Autowired
    AsistenciaRepository asistenciaRepository;


    @Override
    public AsistenciaResponseDTO registrarAsistencia(AsistenciaRequestDTO requestDTO) {
        Usuario usuario = usuarioRepository.findById(requestDTO.getUsuarioId()).
                orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Evento evento = eventoRepository.findById(requestDTO.getEventoId())
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        // Si ya existe asistencia previa, la actualizamos
        Asistencia asistencia = asistenciaRepository
                .findByUsuarioIdAndEventoId(usuario.getId(), evento.getId())
                .orElse(new Asistencia(usuario, evento, EstadoAsistencia.PENDIENTE, ""));

        asistencia.setEstado(requestDTO.getEstado());
        asistencia.setComentario(requestDTO.getComentario());

        asistenciaRepository.save(asistencia);

        return toResponse(asistencia);
    }

    @Override
    public List<AsistenciaResponseDTO> listarAsistenciasPorEvento(Long eventoId) {
        return asistenciaRepository.findByEventoId(eventoId).stream().map(this::toResponse).toList();
    }

    @Override
    public List<AsistenciaResponseDTO> listarAsistenciasPorUsuario(Long usuarioId) {
        return asistenciaRepository.findByUsuarioId(usuarioId)
                .stream().map(this::toResponse).toList();
    }


    /**
     * Metodo privado para convertir una entidad Asistencia a un DTO de respuesta para la API
     * @param a objeto Asistencia
     * @return objeto dfel tipo AsistenciaResponseDTO
     */
    private AsistenciaResponseDTO toResponse(Asistencia a) {
        AsistenciaResponseDTO r = new AsistenciaResponseDTO();
        r.setId(a.getId());
        r.setUsuarioId(a.getUsuario().getId());
        r.setEventoId(a.getEvento().getId());
        r.setEstado(a.getEstado());
        r.setComentario(a.getComentario());
        return r;
    }
}

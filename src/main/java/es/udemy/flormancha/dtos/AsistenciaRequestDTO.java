package es.udemy.flormancha.dtos;

import es.udemy.flormancha.entities.EstadoAsistencia;

public class AsistenciaRequestDTO {
    private Long usuarioId;
    private Long eventoId;
    private EstadoAsistencia estado;
    private String comentario;

    public AsistenciaRequestDTO() {
    }

    public AsistenciaRequestDTO(Long usuarioId, Long eventoId, EstadoAsistencia estado, String comentario) {
        this.usuarioId = usuarioId;
        this.eventoId = eventoId;
        this.estado = estado;
        this.comentario = comentario;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getEventoId() {
        return eventoId;
    }

    public void setEventoId(Long eventoId) {
        this.eventoId = eventoId;
    }

    public EstadoAsistencia getEstado() {
        return estado;
    }

    public void setEstado(EstadoAsistencia estado) {
        this.estado = estado;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}

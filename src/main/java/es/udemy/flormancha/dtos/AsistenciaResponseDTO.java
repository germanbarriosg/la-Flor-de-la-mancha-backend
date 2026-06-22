package es.udemy.flormancha.dtos;

import es.udemy.flormancha.entities.EstadoAsistencia;

public class AsistenciaResponseDTO {

        private Long id;
        private Long usuarioId;
        private Long eventoId;
        private EstadoAsistencia estado;
        private String comentario;

        public AsistenciaResponseDTO() {
        }

        public AsistenciaResponseDTO(Long id, Long usuarioId, Long eventoId, EstadoAsistencia estado, String comentario) {
                this.id = id;
                this.usuarioId = usuarioId;
                this.eventoId = eventoId;
                this.estado = estado;
                this.comentario = comentario;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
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

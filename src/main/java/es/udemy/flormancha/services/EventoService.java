package es.udemy.flormancha.services;

import es.udemy.flormancha.entities.Evento;

import java.util.List;

public interface EventoService {
    /**
     * Devuelve todos los eventos
     * @return lista con los eventos
     */
    List<Evento> findAll();

    /**
     * Guarda un evento
     * @param evento
     * @return evento
     */
    Evento save(Evento evento);
}

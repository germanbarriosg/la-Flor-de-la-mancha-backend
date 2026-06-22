package es.udemy.flormancha.services;

import es.udemy.flormancha.entities.Evento;
import es.udemy.flormancha.repositories.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventoServiceImpl implements EventoService{
    @Autowired
    private EventoRepository eventoRepository;


    @Override
    @Transactional
    public List<Evento> findAll() {
        return (List<Evento>) eventoRepository.findAll();
    }

    @Override
    public Evento save(Evento evento) {
        return eventoRepository.save(evento);
    }
}

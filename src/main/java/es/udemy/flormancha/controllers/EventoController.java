package es.udemy.flormancha.controllers;

import es.udemy.flormancha.entities.Evento;
import es.udemy.flormancha.services.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(originPatterns = "*")
@RestController
@RequestMapping("flormancha/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    public List<Evento> listEventos() {
        return eventoService.findAll();
    }

    @PostMapping("/nuevo")
    public Evento saveEvento(@RequestBody Evento evento) {
        return eventoService.save(evento);
    }
}

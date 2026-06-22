package es.udemy.flormancha.controllers;

import es.udemy.flormancha.dtos.AsistenciaRequestDTO;
import es.udemy.flormancha.dtos.AsistenciaResponseDTO;
import es.udemy.flormancha.services.AsistenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flormancha/asistencias")
@CrossOrigin("*")
public class AsistenciaController {

    @Autowired
    private AsistenciaService asistenciaService;

    @PostMapping("/registrar")
    public ResponseEntity<AsistenciaResponseDTO> registrarAsistencia(
            @RequestBody AsistenciaRequestDTO request) {
        return ResponseEntity.ok(asistenciaService.registrarAsistencia(request));
    }

    @GetMapping("/evento/{eventoId}")
    public List<AsistenciaResponseDTO> asistenciasPorEvento(@PathVariable Long eventoId) {
        return asistenciaService.listarAsistenciasPorEvento(eventoId);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<AsistenciaResponseDTO> asistenciasPorUsuario(@PathVariable Long usuarioId) {
        return asistenciaService.listarAsistenciasPorUsuario(usuarioId);
    }


}

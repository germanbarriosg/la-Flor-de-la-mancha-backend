package es.udemy.flormancha.controllers;

import es.udemy.flormancha.entities.Usuario;
import es.udemy.flormancha.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@CrossOrigin(origins = "http://localhost:8080") // Puerto por configurar.
@CrossOrigin(originPatterns = "*") // mas generica
@RestController
@RequestMapping("flormancha/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    //Devuelve el listado de usuarios
    @GetMapping
    public List<Usuario> listUsers(){return usuarioService.findAll();}

    //RequestBody convierte el JSON del cuerpo de la petición en un objeto Java User
    //@Valid comprueba las validaciones en Usuario.java como por ejemplo @NotEmpty
    //BindingResult recoge los errores de validacion si los hubiera
    @PostMapping()
    public ResponseEntity<?> create(@Valid @RequestBody Usuario usuario, BindingResult result){
        if (result.hasFieldErrors()) {
            return validation(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.save(usuario));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody Usuario usuario, BindingResult result){
        if (result.hasFieldErrors()) {
            return validation(result);
        }

            //antes de guardar hay que asegurar que no se pueda autoasignar el rol de admin
            usuario.setAdmin(false);
            return create(usuario, result);

    }

    /**
     * Metodo que nos devuelve los datos del usuario identificado
     * @param authentication
     * @return
     */
    @GetMapping("/me")
    public ResponseEntity<Usuario> getCurrentUser(Authentication authentication) {

        String username = authentication.getName();
        Usuario user = usuarioService.findByUsername(username);

        return ResponseEntity.ok(user);
    }

    /**
     * Crea un Map para guardar los mensajes de error. Construye el mensaje para cada campo erroneo
     * @param result
     * @return un response entity con los errores y estados 400 bad request
     */
    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err -> {
            errors.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

}
    //ResponseEntity<?> va a devolver cualquier tipo de objeto. Es un generico.


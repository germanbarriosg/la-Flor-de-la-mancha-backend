package es.udemy.flormancha.validation;

import es.udemy.flormancha.services.UsuarioService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExistsByUserNameValidation implements ConstraintValidator<ExistsByUsername, String> {

    @Autowired
    private UsuarioService usuarioService;
    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        return usuarioService.existsByUsername(username);
        //es valido si NO existe el nombre de usuario
    }
}

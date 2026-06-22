package es.udemy.flormancha.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = ExistsByUserNameValidation.class)
@Target(ElementType.FIELD) //sobre atributos de clase
@Retention(RetentionPolicy.RUNTIME) //disponible en tiempo de ejecucion
public @interface ExistsByUsername {
    //Clase que implementa una validacion personalizada para comprobar si un nombre de usuario existe
    String message() default "Este nombre de usuario ya existe";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

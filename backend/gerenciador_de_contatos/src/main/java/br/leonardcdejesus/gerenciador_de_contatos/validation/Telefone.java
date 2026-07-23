package br.leonardcdejesus.gerenciador_de_contatos.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Retention(RUNTIME)
@Target({FIELD, PARAMETER})
@Constraint(validatedBy = TelefoneValidator.class)
public @interface Telefone {

    String message() default "Telefone inválido. Formato esperado (DD) XXXXX-XXXX";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

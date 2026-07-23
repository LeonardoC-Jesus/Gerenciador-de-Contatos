package br.leonardcdejesus.gerenciador_de_contatos.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TelefoneValidator implements ConstraintValidator<Telefone, String> {

    private static final String FORMATO_TELEFONE = "^\\(\\d{2}\\) \\d{5}-\\d{4}$";

    @Override
    public boolean isValid(String telefone, ConstraintValidatorContext context) {
        if (telefone == null || telefone.isBlank()) {
            return false;
        }
        return telefone.matches(FORMATO_TELEFONE);
    }
}

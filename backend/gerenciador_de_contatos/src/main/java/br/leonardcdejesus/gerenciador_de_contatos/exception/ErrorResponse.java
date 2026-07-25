package br.leonardcdejesus.gerenciador_de_contatos.exception;

import lombok.*;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private String message;
    private int status;
    private Map<String, String> errors;
}

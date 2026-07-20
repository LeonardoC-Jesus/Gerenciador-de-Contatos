package br.leonardcdejesus.gerenciador_de_contatos.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Contato {

    private Long id;
    private String nome;
    private Email email;
    private Telefone telefone;
}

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
    private String email;
    private String telefone;
}

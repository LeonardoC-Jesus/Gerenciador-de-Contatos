package br.leonardcdejesus.gerenciador_de_contatos.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContatoResponseDto {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
}

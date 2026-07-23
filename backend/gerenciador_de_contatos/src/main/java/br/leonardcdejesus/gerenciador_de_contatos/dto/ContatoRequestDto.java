package br.leonardcdejesus.gerenciador_de_contatos.dto;

import br.leonardcdejesus.gerenciador_de_contatos.validation.Telefone;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContatoRequestDto {

    @NotBlank
    private String nome;

    @Email
    @NotBlank
    private String email;

    @Telefone
    @NotBlank
    private String telefone;
}

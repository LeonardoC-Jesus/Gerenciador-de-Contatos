package br.leonardcdejesus.gerenciador_de_contatos.controller;

import br.leonardcdejesus.gerenciador_de_contatos.dto.ContatoRequestDto;
import br.leonardcdejesus.gerenciador_de_contatos.dto.ContatoResponseDto;
import br.leonardcdejesus.gerenciador_de_contatos.exception.NotFoundException;
import br.leonardcdejesus.gerenciador_de_contatos.exception.TelefoneFormatException;
import br.leonardcdejesus.gerenciador_de_contatos.model.Contato;
import br.leonardcdejesus.gerenciador_de_contatos.service.ContatoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/contatos")
public class ContatoController {

    private final ContatoService contatoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void postContato(@Valid @RequestBody ContatoRequestDto contatoRequestDto) throws TelefoneFormatException {
        contatoService.criarContato(contatoRequestDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ContatoResponseDto> getAllContatos() {
        return contatoService.pegarTodosOsContatos();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ContatoResponseDto getContatoById(@PathVariable Long id) throws NotFoundException {
        return contatoService.pegarContatoPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void putContatoById(@Valid @PathVariable Long id, @RequestBody ContatoRequestDto contatoRequestDto) throws NotFoundException {
        contatoService.editarContatoPorId(id, contatoRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteContatoById(@PathVariable Long id) {
        contatoService.deletarContatoPorId(id);
    }
}

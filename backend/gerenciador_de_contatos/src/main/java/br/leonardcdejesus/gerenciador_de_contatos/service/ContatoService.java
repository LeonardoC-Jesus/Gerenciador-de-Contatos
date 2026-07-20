package br.leonardcdejesus.gerenciador_de_contatos.service;

import br.leonardcdejesus.gerenciador_de_contatos.dto.ContatoRequestDto;
import br.leonardcdejesus.gerenciador_de_contatos.dto.ContatoResponseDto;
import br.leonardcdejesus.gerenciador_de_contatos.exception.NotFoundException;
import br.leonardcdejesus.gerenciador_de_contatos.exception.TelefoneFormatException;
import br.leonardcdejesus.gerenciador_de_contatos.model.Contato;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContatoService {

    private List<Contato> agenda = new ArrayList<>();

    public void criarContato(ContatoRequestDto contatoDto) throws TelefoneFormatException {

        String telefoneRegex =  "^(?:(?:\\+|00)?(55)\\s?)?(?:\\(?([1-9][0-9])\\)?\\s?)?(?:((?:9\\d|[2-9])\\d{3})\\-?(\\d{4}))$";
        Long idAtual = (long) agenda.size() - 1;

        if (!contatoDto.getTelefone().matches(telefoneRegex)) throw new TelefoneFormatException("Telefone está no formato errado");

        Contato contato = Contato.builder()
                .id(idAtual)
                .nome(contatoDto.getNome())
                .email(contatoDto.getEmail())
                .telefone(contatoDto.getTelefone())
                .build();

        agenda.add(contato);
    }

    public ContatoResponseDto pegarContatoPorId(Long id) throws NotFoundException {
        Contato contato = agenda.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Contato não encontrado"));

        ContatoResponseDto responseDto = ContatoResponseDto.builder()
                .id(contato.getId())
                .nome(contato.getNome())
                .email(contato.getEmail())
                .telefone(contato.getTelefone())
                .build();

        return responseDto;
    }

    public List<ContatoResponseDto> pegarTodosOsContatos() {

        List<ContatoResponseDto> agendaDto =  agenda.stream()
                .map(contato -> ContatoResponseDto.builder()
                        .id(contato.getId())
                        .nome(contato.getNome())
                        .email(contato.getEmail())
                        .telefone(contato.getTelefone())
                        .build())
                .toList();

       return agendaDto;
    }

    public void editarContatoPorId(Long id, Contato contatoAtualizado) throws NotFoundException {
        Contato contato = agenda.stream().filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Contato não encontrado"));

        contato.setNome(contatoAtualizado.getNome());
        contato.setEmail(contatoAtualizado.getEmail());
        contato.setTelefone(contatoAtualizado.getTelefone());
    }

    public void deletarContatoPorId(Long id) {
        agenda.removeIf(contato -> contato.getId().equals(id));
    }


}

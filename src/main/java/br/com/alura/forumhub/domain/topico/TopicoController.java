package br.com.alura.forumhub.domain.topico;

import br.com.alura.forumhub.domain.topico.dto.DadosCadastroTopico;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Topico> cadastrar(@RequestBody DadosCadastroTopico dados) {
        Topico topico = Topico.builder()
                .titulo(dados.titulo())
                .mensagem(dados.mensagem())
                .autor(dados.autor())
                .curso(dados.curso())
                .build();
        repository.save(topico);
        return ResponseEntity.ok(topico);
    }

    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> atualizar(@PathVariable Long id, @RequestBody DadosCadastroTopico dados) {
        return repository.findById(id).map(topico -> {
            topico.setTitulo(dados.titulo());
            topico.setMensagem(dados.mensagem());
            topico.setAutor(dados.autor());
            topico.setCurso(dados.curso());
            repository.save(topico);
            return ResponseEntity.ok(topico);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
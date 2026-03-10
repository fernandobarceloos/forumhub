package br.com.alura.forumhub.domain.topico.dto;

public record DadosCadastroTopico(
        String titulo,
        String mensagem,
        String autor,
        String curso
) {}
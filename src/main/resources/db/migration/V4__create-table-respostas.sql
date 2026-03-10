CREATE TABLE respostas (
                           id BIGINT NOT NULL AUTO_INCREMENT,
                           mensagem TEXT NOT NULL,
                           data_criacao DATETIME NOT NULL,
                           autor_id BIGINT,
                           topico_id BIGINT,
                           solucao BOOLEAN,

                           PRIMARY KEY (id),

                           CONSTRAINT fk_respostas_autor
                               FOREIGN KEY (autor_id)
                                   REFERENCES usuarios(id),

                           CONSTRAINT fk_respostas_topico
                               FOREIGN KEY (topico_id)
                                   REFERENCES topicos(id)
);
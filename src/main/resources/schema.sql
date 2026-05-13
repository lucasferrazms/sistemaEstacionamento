DROP TABLE IF EXISTS movimentacoes;
DROP TABLE IF EXISTS vagas;
DROP TABLE IF EXISTS veiculos;

CREATE TABLE veiculos (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          placa VARCHAR(20) NOT NULL UNIQUE,
                          modelo VARCHAR(100) NOT NULL,
                          cor VARCHAR(50) NOT NULL,
                          tipo VARCHAR(30) NOT NULL
);

CREATE TABLE vagas (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       numero INT NOT NULL,
                       ocupada BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE movimentacoes (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               veiculo_id BIGINT NOT NULL,
                               vaga_id BIGINT NOT NULL,
                               data_entrada TIMESTAMP NOT NULL,
                               data_saida TIMESTAMP NULL,
                               valor_pago DECIMAL(10,2) NULL,

                               CONSTRAINT fk_movimentacao_veiculo
                                   FOREIGN KEY (veiculo_id)
                                       REFERENCES veiculos(id),

                               CONSTRAINT fk_movimentacao_vaga
                                   FOREIGN KEY (vaga_id)
                                       REFERENCES vagas(id)
);
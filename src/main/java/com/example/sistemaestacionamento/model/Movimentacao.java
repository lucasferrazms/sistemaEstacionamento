package com.example.sistemaestacionamento.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacoes")
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "veiculo_id")
    private Veiculo veiculo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vaga_id")
    private Vaga vaga;

    @Column(name = "data_entrada", nullable = false)
    private LocalDateTime dataEntrada;

    @Column(name = "data_saida")
    private LocalDateTime dataSaida;

    @Column(name = "valor_pago")
    private BigDecimal valorPago;

    public Movimentacao() {
    }

    public Movimentacao(Veiculo veiculo, Vaga vaga, LocalDateTime dataEntrada) {
        if (dataEntrada == null) {
            throw new IllegalArgumentException("Data de entrada não pode ser nula.");
        }

        this.veiculo = veiculo;
        this.vaga = vaga;
        this.dataEntrada = dataEntrada;
    }

    public void registrarSaida(LocalDateTime dataSaida) {
        if (this.dataEntrada == null) {
            throw new IllegalStateException("Não é possível registrar saída sem data de entrada.");
        }

        if (this.dataSaida != null) {
            throw new IllegalStateException("Saída já registrada para esta movimentação.");
        }

        this.dataSaida = dataSaida;
        this.valorPago = veiculo.calcularValor(this.dataEntrada, dataSaida);
        this.vaga.liberar();
    }

    public boolean estaAberta() {
        return this.dataSaida == null;
    }

    public Long getId() {
        return id;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Vaga getVaga() {
        return vaga;
    }

    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }
}

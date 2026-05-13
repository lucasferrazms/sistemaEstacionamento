package com.example.sistemaestacionamento.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Table(name = "veiculos")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
public abstract class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String placa;

    @Column(nullable = false)
    private String modelo;

    @Column(nullable = false)
    private String cor;

    protected Veiculo() {
    }

    protected Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
    }

    public BigDecimal calcularValor(LocalDateTime entrada, LocalDateTime saida) {
        if (entrada == null) {
            throw new IllegalArgumentException("Não é possível calcular saída sem data de entrada.");
        }

        if (saida == null) {
            throw new IllegalArgumentException("Data de saída não pode ser nula.");
        }

        if (saida.isBefore(entrada)) {
            throw new IllegalArgumentException("Data de saída não pode ser anterior à entrada.");
        }

        long minutos = Duration.between(entrada, saida).toMinutes();

        long horasCobradas = (long) Math.ceil(minutos / 60.0);

        if (horasCobradas <= 1) {
            return aplicarMultiplicador(BigDecimal.valueOf(5.00));
        }

        BigDecimal valorBase = BigDecimal.valueOf(5.00)
                .add(BigDecimal.valueOf(horasCobradas - 1).multiply(BigDecimal.valueOf(3.00)));

        return aplicarMultiplicador(valorBase);
    }

    protected abstract BigDecimal aplicarMultiplicador(BigDecimal valorBase);

    public Long getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}
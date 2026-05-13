package com.example.sistemaestacionamento.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CARRO")
public class Carro extends Veiculo {

    public Carro() {
    }

    public Carro(String placa, String modelo, String cor) {
        super(placa, modelo, cor);
    }

    @Override
    protected BigDecimal aplicarMultiplicador(BigDecimal valorBase) {
        return valorBase;
    }
}

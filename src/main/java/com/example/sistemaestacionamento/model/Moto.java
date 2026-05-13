package com.example.sistemaestacionamento.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("MOTO")
public class Moto extends Veiculo {

    public Moto() {
    }

    public Moto(String placa, String modelo, String cor) {
        super(placa, modelo, cor);
    }

    @Override
    protected BigDecimal aplicarMultiplicador(BigDecimal valorBase) {
        return valorBase.multiply(BigDecimal.valueOf(0.5));
    }
}
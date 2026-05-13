package com.example.sistemaestacionamento.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CAMINHONETE")
public class Caminhonete extends Veiculo {

    public Caminhonete() {
    }

    public Caminhonete(String placa, String modelo, String cor) {
        super(placa, modelo, cor);
    }

    @Override
    protected BigDecimal aplicarMultiplicador(BigDecimal valorBase) {
        return valorBase.multiply(BigDecimal.valueOf(1.5));
    }
}

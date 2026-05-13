package com.example.sistemaestacionamento.repository;

import com.example.sistemaestacionamento.model.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
}
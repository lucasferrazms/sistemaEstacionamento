package com.example.sistemaestacionamento.repository;

import com.example.sistemaestacionamento.model.Movimentacao;
import com.example.sistemaestacionamento.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    Optional<Movimentacao> findByVeiculoAndDataSaidaIsNull(Veiculo veiculo);

    boolean existsByVeiculoAndDataSaidaIsNull(Veiculo veiculo);

    List<Movimentacao> findByDataSaidaIsNull();

    List<Movimentacao> findByDataSaidaIsNotNull();
}

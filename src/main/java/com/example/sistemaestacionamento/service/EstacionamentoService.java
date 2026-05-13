package com.example.sistemaestacionamento.service;

import com.example.sistemaestacionamento.model.*;
import com.example.sistemaestacionamento.repository.MovimentacaoRepository;
import com.example.sistemaestacionamento.repository.VagaRepository;
import com.example.sistemaestacionamento.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EstacionamentoService {

    private final VeiculoRepository veiculoRepository;
    private final VagaRepository vagaRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public EstacionamentoService(
            VeiculoRepository veiculoRepository,
            VagaRepository vagaRepository,
            MovimentacaoRepository movimentacaoRepository
    ) {
        this.veiculoRepository = veiculoRepository;
        this.vagaRepository = vagaRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional
    public Veiculo cadastrarVeiculo(String placa, String modelo, String cor, String tipo) {
        if (veiculoRepository.existsByPlaca(placa)) {
            throw new IllegalArgumentException("Já existe um veículo cadastrado com essa placa.");
        }

        Veiculo veiculo;

        switch (tipo.toUpperCase()) {
            case "CARRO":
                veiculo = new Carro(placa, modelo, cor);
                break;

            case "MOTO":
                veiculo = new Moto(placa, modelo, cor);
                break;

            case "CAMINHONETE":
                veiculo = new Caminhonete(placa, modelo, cor);
                break;

            default:
                throw new IllegalArgumentException("Tipo de veículo inválido. Use CARRO, MOTO ou CAMINHONETE.");
        }

        return veiculoRepository.save(veiculo);
    }

    @Transactional
    public Vaga cadastrarVaga(Integer numero) {
        Vaga vaga = new Vaga(numero);
        return vagaRepository.save(vaga);
    }

    @Transactional
    public Movimentacao registrarEntrada(String placa, Long vagaId) {
        Veiculo veiculo = veiculoRepository.findByPlaca(placa)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não cadastrado."));

        boolean veiculoJaEstacionado = movimentacaoRepository.existsByVeiculoAndDataSaidaIsNull(veiculo);

        if (veiculoJaEstacionado) {
            throw new IllegalStateException("Este veículo já está estacionado.");
        }

        Vaga vaga = vagaRepository.findById(vagaId)
                .orElseThrow(() -> new IllegalArgumentException("Vaga não encontrada."));

        if (Boolean.TRUE.equals(vaga.getOcupada())) {
            throw new IllegalStateException("Esta vaga já está ocupada.");
        }

        vaga.ocupar();
        vagaRepository.save(vaga);

        Movimentacao movimentacao = new Movimentacao(
                veiculo,
                vaga,
                LocalDateTime.now()
        );

        return movimentacaoRepository.save(movimentacao);
    }

    @Transactional
    public Movimentacao registrarSaida(String placa) {
        Veiculo veiculo = veiculoRepository.findByPlaca(placa)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não cadastrado."));

        Movimentacao movimentacao = movimentacaoRepository
                .findByVeiculoAndDataSaidaIsNull(veiculo)
                .orElseThrow(() -> new IllegalStateException("Este veículo não está estacionado."));

        movimentacao.registrarSaida(LocalDateTime.now());

        return movimentacaoRepository.save(movimentacao);
    }

    public List<Movimentacao> listarVeiculosEstacionados() {
        return movimentacaoRepository.findByDataSaidaIsNull();
    }

    public List<Movimentacao> listarHistorico() {
        return movimentacaoRepository.findAll();
    }

    public List<Movimentacao> listarMovimentacoesFinalizadas() {
        return movimentacaoRepository.findByDataSaidaIsNotNull();
    }

    public List<Veiculo> listarVeiculosCadastrados() {
        return veiculoRepository.findAll();
    }

    public List<Vaga> listarVagas() {
        return vagaRepository.findAll();
    }
}

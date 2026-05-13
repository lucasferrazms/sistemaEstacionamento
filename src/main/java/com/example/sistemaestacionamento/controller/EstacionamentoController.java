package com.example.sistemaestacionamento.controller;

import com.example.sistemaestacionamento.model.Movimentacao;
import com.example.sistemaestacionamento.model.Vaga;
import com.example.sistemaestacionamento.model.Veiculo;
import com.example.sistemaestacionamento.service.EstacionamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estacionamento")
public class EstacionamentoController {

    private final EstacionamentoService estacionamentoService;

    public EstacionamentoController(EstacionamentoService estacionamentoService) {
        this.estacionamentoService = estacionamentoService;
    }

    @PostMapping("/veiculos")
    public Veiculo cadastrarVeiculo(@RequestBody VeiculoRequest request) {
        return estacionamentoService.cadastrarVeiculo(
                request.placa(),
                request.modelo(),
                request.cor(),
                request.tipo()
        );
    }

    @PostMapping("/vagas")
    public Vaga cadastrarVaga(@RequestBody VagaRequest request) {
        return estacionamentoService.cadastrarVaga(request.numero());
    }

    @PostMapping("/entrada")
    public Movimentacao registrarEntrada(@RequestBody EntradaRequest request) {
        return estacionamentoService.registrarEntrada(
                request.placa(),
                request.vagaId()
        );
    }

    @PostMapping("/saida")
    public Movimentacao registrarSaida(@RequestBody SaidaRequest request) {
        return estacionamentoService.registrarSaida(request.placa());
    }

    @GetMapping("/estacionados")
    public List<Movimentacao> listarEstacionados() {
        return estacionamentoService.listarVeiculosEstacionados();
    }

    @GetMapping("/historico")
    public List<Movimentacao> listarHistorico() {
        return estacionamentoService.listarHistorico();
    }

    public record VeiculoRequest(
            String placa,
            String modelo,
            String cor,
            String tipo
    ) {
    }

    public record VagaRequest(
            Integer numero
    ) {
    }

    public record EntradaRequest(
            String placa,
            Long vagaId
    ) {
    }

    public record SaidaRequest(
            String placa
    ) {
    }
}
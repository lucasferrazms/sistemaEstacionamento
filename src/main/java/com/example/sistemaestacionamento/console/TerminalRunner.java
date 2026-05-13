package com.example.sistemaestacionamento.console;

import com.example.sistemaestacionamento.model.Movimentacao;
import com.example.sistemaestacionamento.model.Vaga;
import com.example.sistemaestacionamento.model.Veiculo;
import com.example.sistemaestacionamento.service.EstacionamentoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

@Component
public class TerminalRunner implements CommandLineRunner {

    private final EstacionamentoService estacionamentoService;
    private final Scanner scanner = new Scanner(System.in);

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private final NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public TerminalRunner(EstacionamentoService estacionamentoService) {
        this.estacionamentoService = estacionamentoService;
    }

    @Override
    public void run(String... args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrarVeiculo();
                        break;
                    case 2:
                        cadastrarVaga();
                        break;
                    case 3:
                        registrarEntrada();
                        break;
                    case 4:
                        registrarSaida();
                        break;
                    case 5:
                        listarVeiculosEstacionados();
                        break;
                    case 6:
                        listarHistorico();
                        break;
                    case 7:
                        listarVeiculosCadastrados();
                        break;
                    case 8:
                        listarVagas();
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

            if (opcao != 0) {
                System.out.println();
                System.out.println("Pressione ENTER para continuar...");
                scanner.nextLine();
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("======================================");
        System.out.println("       SISTEMA DE ESTACIONAMENTO      ");
        System.out.println("======================================");
        System.out.println("1 - Cadastrar veículo");
        System.out.println("2 - Cadastrar vaga");
        System.out.println("3 - Registrar entrada");
        System.out.println("4 - Registrar saída");
        System.out.println("5 - Listar veículos estacionados");
        System.out.println("6 - Histórico de movimentações");
        System.out.println("7 - Listar veículos cadastrados");
        System.out.println("8 - Listar vagas");
        System.out.println("0 - Sair");
        System.out.println("======================================");
    }

    private void cadastrarVeiculo() {
        System.out.println("Cadastro de veículo");

        System.out.print("Placa: ");
        String placa = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Cor: ");
        String cor = scanner.nextLine();

        System.out.println("Tipo do veículo:");
        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.println("3 - Caminhonete");

        int opcaoTipo = lerInteiro("Escolha o tipo: ");

        String tipo;

        switch (opcaoTipo) {
            case 1:
                tipo = "CARRO";
                break;
            case 2:
                tipo = "MOTO";
                break;
            case 3:
                tipo = "CAMINHONETE";
                break;
            default:
                throw new IllegalArgumentException("Tipo de veículo inválido.");
        }

        Veiculo veiculo = estacionamentoService.cadastrarVeiculo(placa, modelo, cor, tipo);

        System.out.println("Veículo cadastrado com sucesso!");
        System.out.println("ID: " + veiculo.getId());
        System.out.println("Placa: " + veiculo.getPlaca());
        System.out.println("Modelo: " + veiculo.getModelo());
        System.out.println("Cor: " + veiculo.getCor());
        System.out.println("Tipo: " + veiculo.getClass().getSimpleName());
    }

    private void cadastrarVaga() {
        System.out.println("Cadastro de vaga");

        int numero = lerInteiro("Número da vaga: ");

        Vaga vaga = estacionamentoService.cadastrarVaga(numero);

        System.out.println("Vaga cadastrada com sucesso!");
        System.out.println("ID: " + vaga.getId());
        System.out.println("Número: " + vaga.getNumero());
        System.out.println("Ocupada: " + simOuNao(vaga.getOcupada()));
    }

    private void registrarEntrada() {
        System.out.println("Registro de entrada");

        System.out.print("Placa do veículo: ");
        String placa = scanner.nextLine();

        listarVagas();

        long vagaId = lerLong("Informe o ID da vaga: ");

        Movimentacao movimentacao = estacionamentoService.registrarEntrada(placa, vagaId);

        System.out.println("Entrada registrada com sucesso!");
        imprimirMovimentacao(movimentacao);
    }

    private void registrarSaida() {
        System.out.println("Registro de saída");

        System.out.print("Placa do veículo: ");
        String placa = scanner.nextLine();

        Movimentacao movimentacao = estacionamentoService.registrarSaida(placa);

        System.out.println("Saída registrada com sucesso!");
        imprimirMovimentacao(movimentacao);
    }

    private void listarVeiculosEstacionados() {
        System.out.println("Veículos estacionados no momento");

        List<Movimentacao> movimentacoes = estacionamentoService.listarVeiculosEstacionados();

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhum veículo estacionado no momento.");
            return;
        }

        for (Movimentacao movimentacao : movimentacoes) {
            imprimirMovimentacao(movimentacao);
            System.out.println("--------------------------------------");
        }
    }

    private void listarHistorico() {
        System.out.println("Histórico de movimentações");

        List<Movimentacao> movimentacoes = estacionamentoService.listarHistorico();

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }

        for (Movimentacao movimentacao : movimentacoes) {
            imprimirMovimentacao(movimentacao);
            System.out.println("--------------------------------------");
        }
    }

    private void listarVeiculosCadastrados() {
        System.out.println("Veículos cadastrados");

        List<Veiculo> veiculos = estacionamentoService.listarVeiculosCadastrados();

        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }

        for (Veiculo veiculo : veiculos) {
            System.out.println("ID: " + veiculo.getId());
            System.out.println("Placa: " + veiculo.getPlaca());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Cor: " + veiculo.getCor());
            System.out.println("Tipo: " + veiculo.getClass().getSimpleName());
            System.out.println("--------------------------------------");
        }
    }

    private void listarVagas() {
        System.out.println("Vagas cadastradas");

        List<Vaga> vagas = estacionamentoService.listarVagas();

        if (vagas.isEmpty()) {
            System.out.println("Nenhuma vaga cadastrada.");
            return;
        }

        for (Vaga vaga : vagas) {
            System.out.println("ID: " + vaga.getId()
                    + " | Número: " + vaga.getNumero()
                    + " | Ocupada: " + simOuNao(vaga.getOcupada()));
        }
    }

    private void imprimirMovimentacao(Movimentacao movimentacao) {
        System.out.println("ID movimentação: " + movimentacao.getId());

        System.out.println("Veículo: "
                + movimentacao.getVeiculo().getPlaca()
                + " - "
                + movimentacao.getVeiculo().getModelo()
                + " - "
                + movimentacao.getVeiculo().getClass().getSimpleName());

        System.out.println("Vaga: " + movimentacao.getVaga().getNumero());

        System.out.println("Entrada: "
                + movimentacao.getDataEntrada().format(formatter));

        if (movimentacao.getDataSaida() != null) {
            System.out.println("Saída: "
                    + movimentacao.getDataSaida().format(formatter));
        } else {
            System.out.println("Saída: ainda não registrada");
        }

        BigDecimal valorPago = movimentacao.getValorPago();

        if (valorPago != null) {
            System.out.println("Valor pago: " + moeda.format(valorPago));
        } else {
            System.out.println("Valor pago: ainda não calculado");
        }
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private long lerLong(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                long valor = Long.parseLong(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private String simOuNao(Boolean valor) {
        return Boolean.TRUE.equals(valor) ? "Sim" : "Não";
    }
}

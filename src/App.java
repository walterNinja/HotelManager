import models.Quarto;
import models.Hospede;
import models.Reserva;
import utils.CSVReader;
import utils.CSVWriter;
import managers.HospedeManager;
import managers.QuartoManager;
import managers.ReservaManager;

import java.util.Scanner;

public class App {
    private static final int MAX_QUARTOS = 200;
    private static final int MAX_HOSPEDES = 1000;
    private static final int MAX_RESERVAS = 1000;

    private static Quarto[] quartos;
    private static Hospede[] hospedes;
    private static Reserva[] reservas;

    private static QuartoManager quartoManager;
    private static HospedeManager hospedeManager;
    private static ReservaManager reservaManager;

    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("   HOTELMANAGER - Sistema de");
        System.out.println("   Gestão de Reservas Hoteleiras");
        System.out.println("=================================\n");

        carregarDados();

        // Inicializar        
        quartoManager = new QuartoManager(quartos, reservas);
        hospedeManager = new HospedeManager(hospedes);
        reservaManager = new ReservaManager(reservas, quartos, hospedes);

        // Atualizar estado dos quartos baseado nas reservas
        quartoManager.atualizarEstadoQuartos();


        System.out.println("\n=================================");
        System.out.println("Sistema iniciado com sucesso!");
        System.out.println("=================================");

        // Menu principal
        menuPrincipal();
        
        scanner.close();
    }

//AUXILIARES (Private):
    private static void carregarDados() {
        System.out.println("A carregar dados...\n");
        quartos = CSVReader.carregarQuartos("data/quartos.csv", MAX_QUARTOS);
        hospedes = CSVReader.carregarHospedes("data/hospedes.csv", MAX_HOSPEDES);
        reservas = CSVReader.carregarReservas("data/reservas.csv", MAX_RESERVAS);
    }

    private static void gravarDados() {
        System.out.println();
        CSVWriter.gravarHospedes("data/hospedes.csv", hospedes);
        CSVWriter.gravarReservas("data/reservas.csv", reservas);
    }

    private static void menuPrincipal() {
        int opcao;
        
        do {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║        MENU PRINCIPAL              ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Gestão de Quartos               ║");
            System.out.println("║ 2. Gestão de Hóspedes              ║");
            System.out.println("║ 3. Gestão de Reservas              ║");
            System.out.println("║ 0. Sair                            ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    menuQuartos();
                    break;
                case 2:
                    menuHospedes();
                    break;
                case 3:
                    menuReservas();
                    break;
                case 0:
                    System.out.println("\n=================================");
                    System.out.println("  Obrigado por usar o sistema!");
                    System.out.println("=================================");
                    gravarDados();
                    System.out.println("\n=================================");
                    System.out.println("  Obrigado por usar o sistema!");
                    System.out.println("=================================");
                    break;
                default:
                    System.out.println("\n\u2717 Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 0);
    }

    private static void menuQuartos() {
        int opcao;
        
        do {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║       GESTÃO DE QUARTOS            ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Listar todos os quartos         ║");
            System.out.println("║ 2. Listar quartos livres           ║");
            System.out.println("║ 3. Listar quartos ocupados         ║");
            System.out.println("║ 4. Consultar quarto específico     ║");
            System.out.println("║ 0. Voltar ao menu principal        ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    quartoManager.listarTodosQuartos();
                    break;
                case 2:
                    quartoManager.listarQuartosLivres();
                    break;
                case 3:
                    quartoManager.listarQuartosOcupados();
                    break;
                case 4:
                    System.out.print("\nDigite o ID do quarto: ");
                    int idQuarto = lerInteiro();
                    quartoManager.listarQuartoEspecifico(idQuarto);
                    break;
                case 0:
                    System.out.println("\nA voltar ao menu principal...");
                    break;
                default:
                    System.out.println("\n\u2717 Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 0);
    }

    private static void menuHospedes() {
        int opcao;
        
        do {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║       GESTÃO DE HÓSPEDES           ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Listar todos os hóspedes        ║");
            System.out.println("║ 2. Procurar por documento          ║");
            System.out.println("║ 3. Editar hóspede                  ║");
            System.out.println("║ 4. Adicionar novo hóspede          ║");
            System.out.println("║ 0. Voltar ao menu principal        ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    hospedeManager.listarTodosHospedes();
                    break;
                case 2:
                    System.out.print("\nDigite o documento: ");
                    String documento = scanner.nextLine();
                    hospedeManager.procurarHospedePorDocumento(documento);
                    break;
                case 3:
                    System.out.print("\nDigite o ID do hóspede: ");
                    int idHospede = lerInteiro();
                    System.out.print("Digite o novo nome: ");
                    String novoNome = scanner.nextLine();
                    System.out.print("Digite o novo documento: ");
                    String novoDocumento = scanner.nextLine();
                    hospedeManager.editarHospede(idHospede, novoNome, novoDocumento);
                    break;
                case 4:
                    System.out.print("\nDigite o nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o documento: ");
                    String doc = scanner.nextLine();
                    hospedeManager.adicionarHospede(nome, doc);
                    break;
                case 0:
                    System.out.println("\nA voltar ao menu principal...");
                    break;
                default:
                    System.out.println("\n\u2717 Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 0);
    }

    private static void menuReservas() {
        int opcao;
        
        do {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║       GESTÃO DE RESERVAS           ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Criar nova reserva              ║");
            System.out.println("║ 2. Listar todas as reservas        ║");
            System.out.println("║ 3. Listar reservas por quarto      ║");
            System.out.println("║ 4. Listar reservas por hóspede     ║");
            System.out.println("║ 5. Editar reserva                  ║");
            System.out.println("║ 6. Cancelar reserva                ║");
            System.out.println("║ 0. Voltar ao menu principal        ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    System.out.print("\nID do Hóspede: ");
                    int idHospede = lerInteiro();
                    System.out.print("Número de pessoas: ");
                    int numPessoas = lerInteiro();
                    System.out.print("Data de check-in (YYYY-MM-DD): ");
                    String dataInicio = scanner.nextLine();
                    System.out.print("Data de check-out (YYYY-MM-DD): ");
                    String dataFim = scanner.nextLine();
                    reservaManager.criarReserva(idHospede, numPessoas, dataInicio, dataFim);
                    
                    // Atualizar estado dos quartos após criar reserva
                    quartoManager.atualizarEstadoQuartos();
                    break;
                case 2:
                    reservaManager.listarTodasReservas();
                    break;
                case 3:
                    System.out.print("\nID do Quarto: ");
                    int idQuarto = lerInteiro();
                    reservaManager.listarReservasPorQuarto(idQuarto);
                    break;
                case 4:
                    System.out.print("\nID do Hóspede: ");
                    int idHosp = lerInteiro();
                    reservaManager.listarReservasPorHospede(idHosp);
                    break;
                case 5:
                    System.out.print("\nID da Reserva: ");
                    int idReserva = lerInteiro();
                    System.out.print("Novo número de pessoas: ");
                    int novoNumPessoas = lerInteiro();
                    System.out.print("Nova data de check-in (YYYY-MM-DD): ");
                    String novaDataInicio = scanner.nextLine();
                    System.out.print("Nova data de check-out (YYYY-MM-DD): ");
                    String novaDataFim = scanner.nextLine();
                    reservaManager.editarReserva(idReserva, novoNumPessoas, novaDataInicio, novaDataFim);

                    quartoManager.atualizarEstadoQuartos();
                    break;
                case 6:
                    System.out.print("\nID da Reserva a cancelar: ");
                    int idReservaCancelar = lerInteiro();
                    reservaManager.cancelarReserva(idReservaCancelar);
                    
                    quartoManager.atualizarEstadoQuartos();
                    break;
                case 0:
                    System.out.println("\nA voltar ao menu principal...");
                    break;
                default:
                    System.out.println("\n\u2717 Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 0);
    }

    private static int lerInteiro() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("\u2717 Entrada inválida! Digite um número: ");
            }
        }
    }

}
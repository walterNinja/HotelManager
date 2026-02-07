package managers;

import models.Quarto;
import models.Reserva;
import java.time.LocalDate;

public class QuartoManager {
    private Quarto[] quartos;
    private Reserva[] reservas;
    private int totalQuartos;

    // Construtor
    public QuartoManager(Quarto[] quartos, Reserva[] reservas) {
        this.quartos = quartos;
        this.reservas = reservas;
        this.totalQuartos = contarQuartos();
    }

    // Contar quantos quartos existem no array
    private int contarQuartos() {
        int count = 0;
        for (Quarto q : quartos) {
            if (q != null) {
                count++;
            }
        }
        return count;
    }

    // Listar todos os quartos
    public void listarTodosQuartos() {
        System.out.println("\n========================================");
        System.out.println("          TODOS OS QUARTOS");
        System.out.println("========================================");

        if (totalQuartos == 0) {
            System.out.println("Não existem quartos registados.");
            return;
        }

        System.out.printf("%-5s %-10s %-12s %-10s%n", "ID", "Número", "Capacidade", "Estado");
        System.out.println("----------------------------------------");

        for (Quarto q : quartos) {
            if (q != null) {
                String estado = q.isEstaOcupado() ? "Ocupado" : "Livre";
                System.out.printf("%-5d %-10s %-12d %-10s%n",
                        q.getId(),
                        q.getNumero(),
                        q.getCapacidade(),
                        estado);
            }
        }

        System.out.println("========================================");
        System.out.println("Total de quartos: " + totalQuartos);
        System.out.println("========================================");
    }

    // Listar quartos livres
    public void listarQuartosLivres() {
        System.out.println("\n========================================");
        System.out.println("          QUARTOS LIVRES");
        System.out.println("========================================");

        int count = 0;
        System.out.printf("%-5s %-10s %-12s%n", "ID", "Número", "Capacidade");
        System.out.println("----------------------------------------");

        for (Quarto q : quartos) {
            if (q != null && !q.isEstaOcupado()) {
                System.out.printf("%-5d %-10s %-12d%n",
                        q.getId(),
                        q.getNumero(),
                        q.getCapacidade());
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Não existem quartos livres no momento.");
        }

        System.out.println("========================================");
        System.out.println("Total de quartos livres: " + count);
        System.out.println("========================================");
    }

    // Listar quartos ocupados (com dados de ocupação)
    public void listarQuartosOcupados() {
        System.out.println("\n========================================");
        System.out.println("          QUARTOS OCUPADOS");
        System.out.println("========================================");

        int count = 0;

        for (Quarto q : quartos) {
            if (q != null && q.isEstaOcupado()) {
                // Encontrar a reserva ativa deste quarto
                Reserva reservaAtiva = encontrarReservaAtivaDoQuarto(q.getId());

                System.out.println("\n\u25BA Quarto " + q.getNumero() + " (ID: " + q.getId() + ")");
                System.out.println("  Capacidade: " + q.getCapacidade() + " pessoa(s)");

                if (reservaAtiva != null) {
                    System.out.println("  Reserva ID: " + reservaAtiva.getId());
                    System.out.println("  Nº Hóspedes: " + reservaAtiva.getNumeroHospedes());
                    System.out.println("  Check-in: " + reservaAtiva.getDataInicio());
                    System.out.println("  Check-out: " + reservaAtiva.getDataFim());
                    System.out.println("  ID Hóspede: " + reservaAtiva.getIdHospede());
                }

                count++;
            }
        }

        if (count == 0) {
            System.out.println("Não existem quartos ocupados no momento.");
        }

        System.out.println("\n========================================");
        System.out.println("Total de quartos ocupados: " + count);
        System.out.println("========================================");
    }

    // Listar um quarto específico (mostrar todas as reservas)
    public void listarQuartoEspecifico(int idQuarto) {
        System.out.println("\n========================================");
        System.out.println("      DETALHES DO QUARTO");
        System.out.println("========================================");

        Quarto quarto = encontrarQuartoPorId(idQuarto);

        if (quarto == null) {
            System.out.println("\u2717 Quarto com ID " + idQuarto + " não encontrado!");
            return;
        }

        // Mostrar dados do quarto
        System.out.println("\n\u25BA Informação do Quarto:");
        System.out.println("  ID: " + quarto.getId());
        System.out.println("  Número: " + quarto.getNumero());
        System.out.println("  Capacidade: " + quarto.getCapacidade() + " pessoa(s)");
        System.out.println("  Estado: " + (quarto.isEstaOcupado() ? "Ocupado" : "Livre"));

        // Listar todas as reservas deste quarto
        System.out.println("\n\u25BA Reservas deste Quarto:");
        System.out.println("----------------------------------------");

        int countReservas = 0;
        for (Reserva r : reservas) {
            if (r != null && r.getIdQuarto() == idQuarto) {
                String estadoReserva = r.isAtiva() ? "Ativa" : "Cancelada";
                System.out.println("\n  Reserva ID: " + r.getId());
                System.out.println("  Estado: " + estadoReserva);
                System.out.println("  Nº Hóspedes: " + r.getNumeroHospedes());
                System.out.println("  Check-in: " + r.getDataInicio());
                System.out.println("  Check-out: " + r.getDataFim());
                System.out.println("  ID Hóspede: " + r.getIdHospede());
                System.out.println("  ----------------");
                countReservas++;
            }
        }

        if (countReservas == 0) {
            System.out.println("  Nenhuma reserva registada para este quarto.");
        } else {
            System.out.println("\n  Total de reservas: " + countReservas);
        }

        System.out.println("========================================");
    }

//AUXILIARES (Private):
    // Encontrar quarto por ID
    private Quarto encontrarQuartoPorId(int id) {
        for (Quarto q : quartos) {
            if (q != null && q.getId() == id) {
                return q;
            }
        }
        return null;
    }

    // Encontrar reserva ativa de um quarto (corrente)
    private Reserva encontrarReservaAtivaDoQuarto(int idQuarto) {
        LocalDate hoje = LocalDate.now();

        for (Reserva r : reservas) {
            if (r != null && r.getIdQuarto() == idQuarto && r.isAtiva()) {
                LocalDate dataInicio = LocalDate.parse(r.getDataInicio());
                LocalDate dataFim = LocalDate.parse(r.getDataFim());

                if (!hoje.isBefore(dataInicio) && !hoje.isAfter(dataFim)) {
                    return r;
                }
            }
        }
        return null;
    }

//AUXILIARES (Public):
    // Atualizar estado de ocupação dos quartos
    public void atualizarEstadoQuartos() {
        LocalDate hoje = LocalDate.now();

        for (Quarto q : quartos) {
            if (q != null) {
                q.setEstaOcupado(false);
            }
        }

        for (Reserva r : reservas) {
            if (r != null && r.isAtiva()) {
                LocalDate dataInicio = LocalDate.parse(r.getDataInicio());
                LocalDate dataFim = LocalDate.parse(r.getDataFim());

                if (!hoje.isBefore(dataInicio) && !hoje.isAfter(dataFim)) {
                    Quarto quarto = encontrarQuartoPorId(r.getIdQuarto());
                    if (quarto != null) {
                        quarto.setEstaOcupado(true);
                    }
                }
            }
        }
    }
}

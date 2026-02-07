package managers;

import models.Quarto;
import models.Hospede;
import models.Reserva;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ReservaManager {
    private Reserva[] reservas;
    private Quarto[] quartos;
    private Hospede[] hospedes;
    private int totalReservas;
    private int proximoId;

    // Construtor
    public ReservaManager(Reserva[] reservas, Quarto[] quartos, Hospede[] hospedes) {
        this.reservas = reservas;
        this.quartos = quartos;
        this.hospedes = hospedes;
        this.totalReservas = contarReservas();
        this.proximoId = calcularProximoId();
    }

    // Contar quantas reservas existem no array
    private int contarReservas() {
        int count = 0;
        for (Reserva r : reservas) {
            if (r != null) {
                count++;
            }
        }
        return count;
    }

    // Calcular o próximo ID disponível
    private int calcularProximoId() {
        int maxId = 0;
        for (Reserva r : reservas) {
            if (r != null && r.getId() > maxId) {
                maxId = r.getId();
            }
        }
        return maxId + 1;
    }

    // Criar reserva
    public boolean criarReserva(int idHospede, int numeroHospedes, String dataInicio, String dataFim) {
        System.out.println("\n========================================");
        System.out.println("        CRIAR NOVA RESERVA");
        System.out.println("========================================");

        // Validar se hóspede existe
        Hospede hospede = encontrarHospedePorId(idHospede);
        if (hospede == null) {
            System.out.println("\u2717 Hóspede com ID " + idHospede + " não encontrado!");
            System.out.println("========================================");
            return false;
        }

        // Validar número de hóspedes
        if (numeroHospedes < 1) {
            System.out.println("\u2717 Número de hóspedes deve ser pelo menos 1!");
            System.out.println("========================================");
            return false;
        }

        // Validar formato das datas
        if (!validarFormatoData(dataInicio) || !validarFormatoData(dataFim)) {
            System.out.println("\u2717 Formato de data inválido! Use YYYY-MM-DD");
            System.out.println("========================================");
            return false;
        }

        // Validar ordem das datas
        LocalDate inicio = LocalDate.parse(dataInicio);
        LocalDate fim = LocalDate.parse(dataFim);

        if (inicio.isAfter(fim)) {
            System.out.println("\u2717 Data de início não pode ser posterior à data de fim!");
            System.out.println("  Início: " + dataInicio);
            System.out.println("  Fim: " + dataFim);
            System.out.println("========================================");
            return false;
        }

        // Encontrar quarto adequado
        Quarto quartoDisponivel = encontrarQuartoLivreAdequado(numeroHospedes, dataInicio, dataFim);

        if (quartoDisponivel == null) {
            System.out.println("\u2717 Não há quartos disponíveis para:");
            System.out.println("  " + numeroHospedes + " pessoa(s)");
            System.out.println("  De " + dataInicio + " até " + dataFim);
            System.out.println("========================================");
            return false;
        }

        // Verificar se há espaço no array
        int posicaoLivre = encontrarPosicaoLivre();
        if (posicaoLivre == -1) {
            System.out.println("\u2717 Não há espaço para mais reservas! (limite atingido)");
            System.out.println("========================================");
            return false;
        }

        // Criar a reserva
        Reserva novaReserva = new Reserva(proximoId, quartoDisponivel.getId(), idHospede, 
                                          numeroHospedes, dataInicio, dataFim);
        reservas[posicaoLivre] = novaReserva;
        proximoId++;
        totalReservas++;

        System.out.println("\u2713 Reserva criada com sucesso!");
        System.out.println("\n\u25BA Detalhes da Reserva:");
        System.out.println("  ID Reserva: " + novaReserva.getId());
        System.out.println("  Quarto: " + quartoDisponivel.getNumero() + " (Capacidade: " + quartoDisponivel.getCapacidade() + ")");
        System.out.println("  Hóspede: " + hospede.getNome() + " (Doc: " + hospede.getDocumento() + ")");
        System.out.println("  Nº Pessoas: " + numeroHospedes);
        System.out.println("  Check-in: " + dataInicio);
        System.out.println("  Check-out: " + dataFim);
        System.out.println("========================================");

        return true;
    }

    // Listar todas as reservas
    public void listarTodasReservas() {
        System.out.println("\n========================================");
        System.out.println("        TODAS AS RESERVAS");
        System.out.println("========================================");

        if (totalReservas == 0) {
            System.out.println("Não existem reservas registadas.");
            System.out.println("========================================");
            return;
        }

        int count = 0;

        for (Reserva r : reservas) {
            if (r != null) {
                Quarto quarto = encontrarQuartoPorId(r.getIdQuarto());
                Hospede hospede = encontrarHospedePorId(r.getIdHospede());

                String estado = r.isAtiva() ? "ATIVA" : "CANCELADA";

                System.out.println("\n\u25BA Reserva #" + r.getId() + " [" + estado + "]");
                System.out.println("  Quarto: " + (quarto != null ? quarto.getNumero() : "N/A"));
                System.out.println("  Hóspede: " + (hospede != null ? hospede.getNome() : "N/A"));
                System.out.println("  Nº Pessoas: " + r.getNumeroHospedes());
                System.out.println("  Check-in: " + r.getDataInicio());
                System.out.println("  Check-out: " + r.getDataFim());
                System.out.println("  ----------------");
                count++;
            }
        }

        System.out.println("\n========================================");
        System.out.println("Total de reservas: " + count);
        System.out.println("========================================");
    }

    // Listar reservas por quarto (presentes ou futuras)
    public void listarReservasPorQuarto(int idQuarto) {
        System.out.println("\n========================================");
        System.out.println("   RESERVAS DO QUARTO (ID: " + idQuarto + ")");
        System.out.println("========================================");

        Quarto quarto = encontrarQuartoPorId(idQuarto);
        if (quarto == null) {
            System.out.println("\u2717 Quarto com ID " + idQuarto + " não encontrado!");
            System.out.println("========================================");
            return;
        }

        System.out.println("Quarto: " + quarto.getNumero() + " (Capacidade: " + quarto.getCapacidade() + ")");
        System.out.println("----------------------------------------");

        LocalDate hoje = LocalDate.now();
        int count = 0;

        for (Reserva r : reservas) {
            if (r != null && r.getIdQuarto() == idQuarto && r.isAtiva()) {
                LocalDate dataFim = LocalDate.parse(r.getDataFim());
                
                // Mostrar apenas reservas presentes ou futuras
                if (!dataFim.isBefore(hoje)) {
                    Hospede hospede = encontrarHospedePorId(r.getIdHospede());
                    
                    System.out.println("\n\\u25BA Reserva #" + r.getId());
                    System.out.println("  Hóspede: " + (hospede != null ? hospede.getNome() : "N/A"));
                    System.out.println("  Nº Pessoas: " + r.getNumeroHospedes());
                    System.out.println("  Check-in: " + r.getDataInicio());
                    System.out.println("  Check-out: " + r.getDataFim());
                    System.out.println("  ----------------");
                    count++;
                }
            }
        }

        if (count == 0) {
            System.out.println("\nNão há reservas presentes ou futuras para este quarto.");
        }

        System.out.println("\n========================================");
        System.out.println("Total de reservas (presentes/futuras): " + count);
        System.out.println("========================================");
    }

    // Listar reservas por hóspede (presentes ou futuras)
    public void listarReservasPorHospede(int idHospede) {
        System.out.println("\n========================================");
        System.out.println("   RESERVAS DO HÓSPEDE (ID: " + idHospede + ")");
        System.out.println("========================================");

        Hospede hospede = encontrarHospedePorId(idHospede);
        if (hospede == null) {
            System.out.println("\u2717 Hóspede com ID " + idHospede + " não encontrado!");
            System.out.println("========================================");
            return;
        }

        System.out.println("Hóspede: " + hospede.getNome() + " (Doc: " + hospede.getDocumento() + ")");
        System.out.println("----------------------------------------");

        LocalDate hoje = LocalDate.now();
        int count = 0;

        for (Reserva r : reservas) {
            if (r != null && r.getIdHospede() == idHospede && r.isAtiva()) {
                LocalDate dataFim = LocalDate.parse(r.getDataFim());
                
                // Mostrar apenas reservas presentes ou futuras
                if (!dataFim.isBefore(hoje)) {
                    Quarto quarto = encontrarQuartoPorId(r.getIdQuarto());
                    
                    System.out.println("\n\u25BA Reserva #" + r.getId());
                    System.out.println("  Quarto: " + (quarto != null ? quarto.getNumero() : "N/A"));
                    System.out.println("  Nº Pessoas: " + r.getNumeroHospedes());
                    System.out.println("  Check-in: " + r.getDataInicio());
                    System.out.println("  Check-out: " + r.getDataFim());
                    System.out.println("  ----------------");
                    count++;
                }
            }
        }

        if (count == 0) {
            System.out.println("\nNão há reservas presentes ou futuras para este hóspede.");
        }
        
        System.out.println("\n========================================");
        System.out.println("Total de reservas (presentes/futuras): " + count);
        System.out.println("========================================");
    }

    // Editar reserva
    public boolean editarReserva(int idReserva, int novoNumeroHospedes, String novaDataInicio, String novaDataFim) {
        System.out.println("\n========================================");
        System.out.println("        EDITAR RESERVA");
        System.out.println("========================================");

        // Encontrar a reserva
        Reserva reserva = encontrarReservaPorId(idReserva);
        if (reserva == null) {
            System.out.println("\u2717 Reserva com ID " + idReserva + " não encontrada!");
            System.out.println("========================================");
            return false;
        }

        if (!reserva.isAtiva()) {
            System.out.println("\u2717 Não é possível editar uma reserva cancelada!");
            System.out.println("========================================");
            return false;
        }

        System.out.println("\nDados atuais:");
        System.out.println("  Nº Pessoas: " + reserva.getNumeroHospedes());
        System.out.println("  Check-in: " + reserva.getDataInicio());
        System.out.println("  Check-out: " + reserva.getDataFim());

        // Validar novo número de hóspedes
        if (novoNumeroHospedes < 1) {
            System.out.println("\n\u2717 Número de hóspedes deve ser pelo menos 1!");
            System.out.println("========================================");
            return false;
        }

        // Validar formato das novas datas
        if (!validarFormatoData(novaDataInicio) || !validarFormatoData(novaDataFim)) {
            System.out.println("\n\u2717 Formato de data inválido! Use YYYY-MM-DD");
            System.out.println("========================================");
            return false;
        }

        // Validar ordem das datas
        LocalDate inicio = LocalDate.parse(novaDataInicio);
        LocalDate fim = LocalDate.parse(novaDataFim);

        if (inicio.isAfter(fim)) {
            System.out.println("\n\u2717 Data de início não pode ser posterior à data de fim!");
            System.out.println("========================================");
            return false;
        }

        // Validar capacidade do quarto
        Quarto quarto = encontrarQuartoPorId(reserva.getIdQuarto());
        if (quarto != null && novoNumeroHospedes > quarto.getCapacidade()) {
            System.out.println("\n\u2717 Número de hóspedes (" + novoNumeroHospedes + 
                             ") excede a capacidade do quarto (" + quarto.getCapacidade() + ")!");
            System.out.println("========================================");
            return false;
        }

        // Verificar se as novas datas criam conflito (ignorando a própria reserva)
        if (!quartoDisponivelNasDatasParaEdicao(reserva.getIdQuarto(), novaDataInicio, novaDataFim, idReserva)) {
            System.out.println("\n\u2717 As novas datas conflitam com outra reserva existente!");
            System.out.println("========================================");
            return false;
        }

        // Atualizar a reserva
        reserva.setNumeroHospedes(novoNumeroHospedes);
        reserva.setDataInicio(novaDataInicio);
        reserva.setDataFim(novaDataFim);

        System.out.println("\n\u2713 Reserva atualizada com sucesso!");
        System.out.println("\nNovos dados:");
        System.out.println("  Nº Pessoas: " + reserva.getNumeroHospedes());
        System.out.println("  Check-in: " + reserva.getDataInicio());
        System.out.println("  Check-out: " + reserva.getDataFim());
        System.out.println("========================================");

        return true;
    }

    // 6. Cancelar reserva
    public boolean cancelarReserva(int idReserva) {
        System.out.println("\n========================================");
        System.out.println("        CANCELAR RESERVA");
        System.out.println("========================================");

        Reserva reserva = encontrarReservaPorId(idReserva);
        if (reserva == null) {
            System.out.println("\u2717 Reserva com ID " + idReserva + " não encontrada!");
            System.out.println("========================================");
            return false;
        }

        if (!reserva.isAtiva()) {
            System.out.println("\u2717 Esta reserva já está cancelada!");
            System.out.println("========================================");
            return false;
        }

// Mostrar detalhes da reserva a cancelar
        Quarto quarto = encontrarQuartoPorId(reserva.getIdQuarto());
        Hospede hospede = encontrarHospedePorId(reserva.getIdHospede());

        System.out.println("\nReserva a cancelar:");
        System.out.println("  ID: " + reserva.getId());
        System.out.println("  Quarto: " + (quarto != null ? quarto.getNumero() : "N/A"));
        System.out.println("  Hóspede: " + (hospede != null ? hospede.getNome() : "N/A"));
        System.out.println("  Check-in: " + reserva.getDataInicio());
        System.out.println("  Check-out: " + reserva.getDataFim());

        // Cancelar a reserva
        reserva.setAtiva(false);

        System.out.println("\n\u2713 Reserva cancelada com sucesso!");
        System.out.println("========================================");

        return true;

    }

    // Validar formato de data (YYYY-MM-DD)
    private boolean validarFormatoData(String data) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate.parse(data, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Encontrar quarto livre adequado (capacidade >= nº hóspedes, o mais próximo possível)
    private Quarto encontrarQuartoLivreAdequado(int numeroHospedes, String dataInicio, String dataFim) {
        Quarto melhorQuarto = null;
        int menorDiferenca = Integer.MAX_VALUE;

        for (Quarto q : quartos) {
            if (q != null && q.getCapacidade() >= numeroHospedes) {
                // Verificar se o quarto está disponível nas datas
                if (quartoDisponivelNasDatas(q.getId(), dataInicio, dataFim)) {
                    // Escolher o quarto com capacidade mais próxima do número de hóspedes
                    int diferenca = q.getCapacidade() - numeroHospedes;
                    if (diferenca < menorDiferenca) {
                        menorDiferenca = diferenca;
                        melhorQuarto = q;
                    }
                }
            }
        }

        return melhorQuarto;
    }

    // Verificar se quarto está disponível nas datas (sem conflito com outras reservas)
    private boolean quartoDisponivelNasDatas(int idQuarto, String dataInicio, String dataFim) {
        LocalDate inicioNova = LocalDate.parse(dataInicio);
        LocalDate fimNova = LocalDate.parse(dataFim);

        for (Reserva r : reservas) {
            if (r != null && r.getIdQuarto() == idQuarto && r.isAtiva()) {
                LocalDate inicioExistente = LocalDate.parse(r.getDataInicio());
                LocalDate fimExistente = LocalDate.parse(r.getDataFim());

                // Verificar se há sobreposição de datas
                // Há conflito se: (inicio1 <= fim2) E (fim1 >= inicio2)
                if (!inicioNova.isAfter(fimExistente) && !fimNova.isBefore(inicioExistente)) {
                    return false; // Há conflito
                }
            }
        }

        return true; // Sem conflitos
    }

//AUXILIARES (Private):
    private boolean quartoDisponivelNasDatasParaEdicao(int idQuarto, String dataInicio, String dataFim, int idReservaIgnorar) {
        LocalDate inicioNova = LocalDate.parse(dataInicio);
        LocalDate fimNova = LocalDate.parse(dataFim);

        for (Reserva r : reservas) {
            if (r != null && r.getIdQuarto() == idQuarto && r.isAtiva() && r.getId() != idReservaIgnorar) {
                LocalDate inicioExistente = LocalDate.parse(r.getDataInicio());
                LocalDate fimExistente = LocalDate.parse(r.getDataFim());

                // Verificar se há sobreposição de datas
                if (!inicioNova.isAfter(fimExistente) && !fimNova.isBefore(inicioExistente)) {
                    return false; // Há conflito
                }
            }
        }

        return true; // Sem conflitos
    }

    private Reserva encontrarReservaPorId(int id) {
        for (Reserva r : reservas) {
            if (r != null && r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    private Hospede encontrarHospedePorId(int id) {
        for (Hospede h : hospedes) {
            if (h != null && h.getId() == id) {
                return h;
            }
        }
        return null;
    }

    private Quarto encontrarQuartoPorId(int id) {
        for (Quarto q : quartos) {
            if (q != null && q.getId() == id) {
                return q;
            }
        }
        return null;
    }

    private int encontrarPosicaoLivre() {
        for (int i = 0; i < reservas.length; i++) {
            if (reservas[i] == null) {
                return i;
            }
        }
        return -1;
    }

    // Getters
    public Reserva[] getReservas() {
        return reservas;
    }

    public int getTotalReservas() {
        return totalReservas;
    }

}

package managers;

import models.Hospede;

public class HospedeManager {
    private Hospede[] hospedes;
    private int totalHospedes;
    private int proximoId;

    // Construtor
    public HospedeManager(Hospede[] hospedes) {
        this.hospedes = hospedes;
        this.totalHospedes = contarHospedes();
        this.proximoId = calcularProximoId();
    }

    // Contar quantos hóspedes existem no array
    private int contarHospedes() {
        int count = 0;
        for (Hospede h : hospedes) {
            if (h != null) {
                count++;
            }
        }
        return count;
    }

    // Calcular o próximo ID disponível
    private int calcularProximoId() {
        int maxId = 0;
        for (Hospede h : hospedes) {
            if (h != null && h.getId() > maxId) {
                maxId = h.getId();
            }
        }
        return maxId + 1;
    }

    // Listar todos os hóspedes
    public void listarTodosHospedes() {
        System.out.println("\n========================================");
        System.out.println("          TODOS OS HÓSPEDES");
        System.out.println("========================================");

        if (totalHospedes == 0) {
            System.out.println("Não existem hóspedes registados.");
            return;
        }

        System.out.printf("%-5s %-25s %-15s%n", "ID", "Nome", "Documento");
        System.out.println("----------------------------------------");

        for (Hospede h : hospedes) {
            if (h != null) {
                System.out.printf("%-5d %-25s %-15s%n",
                        h.getId(),
                        h.getNome(),
                        h.getDocumento());
            }
        }

        System.out.println("========================================");
        System.out.println("Total de hóspedes: " + totalHospedes);
        System.out.println("========================================");
    }

    // Procurar hóspede por documento
    public void procurarHospedePorDocumento(String documento) {
        System.out.println("\n========================================");
        System.out.println("      PROCURAR HÓSPEDE");
        System.out.println("========================================");

        if (documento == null || documento.trim().isEmpty()) {
            System.out.println("\u2717 Documento inválido!");
            return;
        }

        Hospede hospede = encontrarHospedePorDocumento(documento);

        if (hospede == null) {
            System.out.println("\u2717 Hóspede com documento '" + documento + "' não encontrado!");
        } else {
            System.out.println("\n\u2713 Hóspede encontrado:");
            System.out.println("  ID: " + hospede.getId());
            System.out.println("  Nome: " + hospede.getNome());
            System.out.println("  Documento: " + hospede.getDocumento());
        }

        System.out.println("========================================");
    }

    // Editar hóspede
    public void editarHospede(int id, String novoNome, String novoDocumento) {
        System.out.println("\n========================================");
        System.out.println("        EDITAR HÓSPEDE");
        System.out.println("========================================");

        // Encontrar o hóspede
        Hospede hospede = encontrarHospedePorId(id);

        if (hospede == null) {
            System.out.println("\u2717 Hóspede com ID " + id + " não encontrado!");
            System.out.println("========================================");
            return;
        }

        System.out.println("\nDados atuais:");
        System.out.println("  Nome: " + hospede.getNome());
        System.out.println("  Documento: " + hospede.getDocumento());

        // Validar novo nome
        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("\n\u2717 Nome não pode estar vazio!");
            System.out.println("========================================");
            return;
        }

        // Validar novo documento
        if (novoDocumento == null || novoDocumento.trim().isEmpty()) {
            System.out.println("\n\u2717 Documento não pode estar vazio!");
            System.out.println("========================================");
            return;
        }

        // Verificar se o novo documento já existe (mas não é do próprio hóspede)
        if (!novoDocumento.equals(hospede.getDocumento())) {
            if (documentoJaExiste(novoDocumento)) {
                System.out.println("\n\u2717 Já existe outro hóspede com o documento '" + novoDocumento + "'!");
                System.out.println("========================================");
                return;
            }
        }

        // Atualizar dados
        hospede.setNome(novoNome.trim());
        hospede.setDocumento(novoDocumento.trim());

        System.out.println("\n\u2713 Hóspede atualizado com sucesso!");
        System.out.println("\nNovos dados:");
        System.out.println("  Nome: " + hospede.getNome());
        System.out.println("  Documento: " + hospede.getDocumento());
        System.out.println("========================================");
    }

    // Adicionar novo hóspede (para funcionalidades futuras)
    public boolean adicionarHospede(String nome, String documento) {
        System.out.println("\n========================================");
        System.out.println("      ADICIONAR NOVO HÓSPEDE");
        System.out.println("========================================");

        // Validações
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("\u2717 Nome não pode estar vazio!");
            System.out.println("========================================");
            return false;
        }

        if (documento == null || documento.trim().isEmpty()) {
            System.out.println("\u2717 Documento não pode estar vazio!");
            System.out.println("========================================");
            return false;
        }

        // Verificar se documento já existe
        if (documentoJaExiste(documento)) {
            System.out.println("\u2717 Já existe um hóspede com o documento '" + documento + "'!");
            System.out.println("========================================");
            return false;
        }

        // Verificar se há espaço no array
        int posicaoLivre = encontrarPosicaoLivre();
        if (posicaoLivre == -1) {
            System.out.println("\u2717 Não há espaço para mais hóspedes! (limite atingido)");
            System.out.println("========================================");
            return false;
        }

        // Criar novo hóspede
        Hospede novoHospede = new Hospede(proximoId, nome.trim(), documento.trim());
        hospedes[posicaoLivre] = novoHospede;
        proximoId++;
        totalHospedes++;

        System.out.println("\u2713 Hóspede adicionado com sucesso!");
        System.out.println("  ID: " + novoHospede.getId());
        System.out.println("  Nome: " + novoHospede.getNome());
        System.out.println("  Documento: " + novoHospede.getDocumento());
        System.out.println("========================================");

        return true;
    }

//AUXILIARES (Private):
    private Hospede encontrarHospedePorId(int id) {
        for (Hospede h : hospedes) {
            if (h != null && h.getId() == id) {
                return h;
            }
        }
        return null;
    }

    private Hospede encontrarHospedePorDocumento(String documento) {
        for (Hospede h : hospedes) {
            if (h != null && h.getDocumento().equals(documento)) {
                return h;
            }
        }
        return null;
    }

    private boolean documentoJaExiste(String documento) {
        for (Hospede h : hospedes) {
            if (h != null && h.getDocumento().equals(documento)) {
                return true;
            }
        }
        return false;
    }

    private int encontrarPosicaoLivre() {
        for (int i = 0; i < hospedes.length; i++) {
            if (hospedes[i] == null) {
                return i;
            }
        }
        return -1;
    }

    // Getter para usar em outras classes
    public Hospede[] getHospedes() {
        return hospedes;
    }

    public int getTotalHospedes() {
        return totalHospedes;
    }
}

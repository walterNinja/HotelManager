package models;

public class Reserva {
    private int id;
    private int idQuarto;
    private int idHospede;
    private int numeroHospedes;
    private String dataInicio;
    private String dataFim;
    private boolean ativa;

// Construtor
    public Reserva(int id, int idQuarto, int idHospede, int numeroHospedes, 
                   String dataInicio, String dataFim) {
        this.id = id;
        this.idQuarto = idQuarto;
        this.idHospede = idHospede;
        this.numeroHospedes = numeroHospedes;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.ativa = true;
    }

// Ler e Escrever
    public int getId() {
        return id;
    }

    public int getIdQuarto() {
        return idQuarto;
    }

    public int getIdHospede() {
        return idHospede;
    }

    public int getNumeroHospedes() {
        return numeroHospedes;
    }

    public void setNumeroHospedes(int numeroHospedes) {
        this.numeroHospedes = numeroHospedes;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "id=" + id +
                ", idQuarto=" + idQuarto +
                ", idHospede=" + idHospede +
                ", numeroHospedes=" + numeroHospedes +
                ", dataInicio='" + dataInicio + '\'' +
                ", dataFim='" + dataFim + '\'' +
                ", ativa=" + ativa +
                '}';
    }
}

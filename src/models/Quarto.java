package models;

public class Quarto {
    private int id;
    private String numero;
    private int capacidade;
    private boolean estaOcupado;

// Construtor
    public Quarto(int id, String numero, int capacidade) {
        this.id = id;
        this.numero = numero;
        this.capacidade = capacidade;
        this.estaOcupado = false;
    }

// Ler e Escrever
    public int getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public boolean isEstaOcupado() {
        return estaOcupado;
    }

    public void setEstaOcupado(boolean estaOcupado) {
        this.estaOcupado = estaOcupado;
    }

    @Override
    public String toString() {
        return "Quarto{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", capacidade=" + capacidade +
                ", estaOcupado=" + estaOcupado +
                '}';
    }
}

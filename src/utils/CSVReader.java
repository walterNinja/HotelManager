package utils;

import models.Quarto;
import models.Hospede;
import models.Reserva;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static Quarto[] carregarQuartos(String ficheiro, int maxQuartos) {
        Quarto[] quartos = new Quarto[maxQuartos]; //Necessário para a alocação de memória fixa do array
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ficheiro))) {
            String linha = br.readLine();
            
            while ((linha = br.readLine()) != null && count < maxQuartos) {
                String[] dados = linha.split(",");
                if (dados.length == 3) {
                    int id = Integer.parseInt(dados[0].trim());
                    String numero = dados[1].trim();
                    int capacidade = Integer.parseInt(dados[2].trim());
                    
                    quartos[count] = new Quarto(id, numero, capacidade);
                    count++;
                }
            }
            System.out.println("\u2713 " + count + " quartos carregados com sucesso.");
            
        } catch (IOException e) {
            System.out.println("\u2717 Erro ao carregar quartos: " + e.getMessage());
        }

        return quartos;
    }

    public static Hospede[] carregarHospedes(String ficheiro, int maxHospedes) {
        Hospede[] hospedes = new Hospede[maxHospedes]; //Necessário para a alocação de memória fixa do array
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ficheiro))) {
            String linha = br.readLine();
            
            while ((linha = br.readLine()) != null && count < maxHospedes) {
                String[] dados = linha.split(",");
                if (dados.length == 3) {
                    int id = Integer.parseInt(dados[0].trim());
                    String nome = dados[1].trim();
                    String documento = dados[2].trim();
                    
                    hospedes[count] = new Hospede(id, nome, documento);
                    count++;
                }
            }
            System.out.println("\u2713 " + count + " hóspedes carregados com sucesso.");
            
        } catch (IOException e) {
            System.out.println("\u2717 Erro ao carregar hóspedes: " + e.getMessage());
        }

        return hospedes;
    }

    public static Reserva[] carregarReservas(String ficheiro, int maxReservas) {
        Reserva[] reservas = new Reserva[maxReservas]; //Necessário para a alocação de memória fixa do array
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ficheiro))) {
            String linha = br.readLine();
            
            while ((linha = br.readLine()) != null && count < maxReservas) {
                String[] dados = linha.split(",");
                if (dados.length == 7) {
                    int id = Integer.parseInt(dados[0].trim());
                    int idQuarto = Integer.parseInt(dados[1].trim());
                    int idHospede = Integer.parseInt(dados[2].trim());
                    int numeroHospedes = Integer.parseInt(dados[3].trim());
                    String dataInicio = dados[4].trim();
                    String dataFim = dados[5].trim();
                    boolean ativa = Boolean.parseBoolean(dados[6].trim());
                    
                    Reserva reserva = new Reserva(id, idQuarto, idHospede, 
                                                   numeroHospedes, dataInicio, dataFim);
                    reserva.setAtiva(ativa);
                    reservas[count] = reserva;
                    count++;
                }
            }
            System.out.println("\u2713 " + count + " reservas carregadas com sucesso.");
            
        } catch (IOException e) {
            System.out.println("\u2717 Erro ao carregar reservas: " + e.getMessage());
        }

        return reservas;
    }
}
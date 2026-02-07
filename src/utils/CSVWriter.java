package utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import models.Hospede;
import models.Reserva;

public class CSVWriter {
    // Gravar hóspedes
    public static boolean gravarHospedes(String ficheiro, Hospede[] hospedes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ficheiro))) {
            // Escrever cabeçalho
            bw.write("id,nome,documento");
            bw.newLine();
            
            // Escrever cada hóspede
            for (Hospede h : hospedes) {
                if (h != null) {
                    bw.write(h.getId() + "," + 
                            h.getNome() + "," + 
                            h.getDocumento());
                    bw.newLine();
                }
            }
            
            System.out.println("✓ Hóspedes gravados com sucesso.");
            return true;
            
        } catch (IOException e) {
            System.out.println("✗ Erro ao gravar hóspedes: " + e.getMessage());
            return false;
        }
    }

    // Gravar reservas
    public static boolean gravarReservas(String ficheiro, Reserva[] reservas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ficheiro))) {
            // Escrever cabeçalho
            bw.write("id,idQuarto,idHospede,numeroHospedes,dataInicio,dataFim,ativa");
            bw.newLine();
            
            // Escrever cada reserva
            for (Reserva r : reservas) {
                if (r != null) {
                    bw.write(r.getId() + "," + 
                            r.getIdQuarto() + "," + 
                            r.getIdHospede() + "," + 
                            r.getNumeroHospedes() + "," + 
                            r.getDataInicio() + "," + 
                            r.getDataFim() + "," + 
                            r.isAtiva());
                    bw.newLine();
                }
            }
            
            System.out.println("✓ Reservas gravadas com sucesso.");
            return true;
            
        } catch (IOException e) {
            System.out.println("✗ Erro ao gravar reservas: " + e.getMessage());
            return false;
        }
    }
}

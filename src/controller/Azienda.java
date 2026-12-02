package controller;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import factory.DipendenteFactory;
import model.Dipendente;

public class Azienda {
    private static final String FILE_CSV = "./datiDipendenti.csv";
    private List<Dipendente> dipendenti = new ArrayList<>();

    public Azienda() {
        caricaDaCSV();
    }

    public List<Dipendente> getDipendenti() {
        return dipendenti;
    }

    public void aggiungiDipendente(Dipendente d) {
        dipendenti.add(d);
        salvaSuCSV();
    }

    public Dipendente cercaDipendente(String nome) {
        for (Dipendente d : dipendenti) {
            if (d.getNome().equalsIgnoreCase(nome.trim())) {
                return d;
            }
        }
        return null;
    }

    public boolean rimuoviDipendente(String nome) {
        Dipendente trovato = cercaDipendente(nome);
        if (trovato != null) {
            dipendenti.remove(trovato);
            salvaSuCSV();
            return true;
        }
        return false;
    }

    private void caricaDaCSV() {
        File file = new File(FILE_CSV);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String riga;
            while ((riga = br.readLine()) != null) {
                if (riga.isBlank()) continue;
                String[] campi = riga.split(",");
                DipendenteFactory factory = DipendenteFactory.getFactory(campi[0]);
                dipendenti.add(factory.creaDipendente(campi));
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Errore lettura CSV: " + e.getMessage());
        }
    }

    private void salvaSuCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_CSV))) {
            for (Dipendente d : dipendenti) {
                pw.println(d.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Errore scrittura CSV: " + e.getMessage());
        }
    }
}
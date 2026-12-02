package model;

import java.util.ArrayList;
import java.util.List;

public class Sviluppatore extends Dipendente {
    private List<String> linguaggi = new ArrayList<>();

    public Sviluppatore(String nome, double stipendioBase, String... linguaggi) {
        super(nome, stipendioBase);
        for (String lang : linguaggi) {
            addLinguaggio(lang);
        }
    }

    public List<String> getLinguaggi() {
        return linguaggi;
    }

    public void addLinguaggio(String linguaggio) {
        if (linguaggio != null && !linguaggio.isBlank()) {
            this.linguaggi.add(linguaggio.trim());
        }
    }

    @Override
    public double calcolaStipendio() {
        // Bonus di 100€ per ogni linguaggio conosciuto
        return getStipendioBase() + (linguaggi.size() * 100);
    }

    @Override
    public String toCSV() {
        // Usiamo ';' per separare i linguaggi dentro il campo CSV
        return "SVILUPPATORE," + getNome() + "," + getStipendioBase() + "," + String.join(";", linguaggi);
    }

    @Override
    public String toString() {
        return "[Sviluppatore] " + super.toString() + " | Linguaggi: " + linguaggi;
    }
}
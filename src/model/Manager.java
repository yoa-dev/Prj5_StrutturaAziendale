package model;

import java.util.ArrayList;
import java.util.List;

public class Manager extends Dipendente {
    private double bonus;
    private List<String> progetti = new ArrayList<>();

    public Manager(String nome, double stipendioBase, double bonus, String... progetti) {
        super(nome, stipendioBase);
        this.bonus = bonus;
        for (String p : progetti) {
            if (p != null && !p.isBlank()) {
                this.progetti.add(p.trim());
            }
        }
    }

    @Override
    public double calcolaStipendio() {
        return getStipendioBase() + bonus;
    }

    @Override
    public String toCSV() {
        return "MANAGER," + getNome() + "," + getStipendioBase() + "," + bonus + "," + String.join(";", progetti);
    }

    @Override
    public String toString() {
        return "[Manager] " + super.toString() + " | Bonus: " + bonus + "€ | Progetti: " + progetti;
    }
}

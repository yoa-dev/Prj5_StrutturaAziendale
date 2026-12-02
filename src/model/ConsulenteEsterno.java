package model;

public class ConsulenteEsterno extends Dipendente {
    private String agenzia;
    private int giorniLavorati;

    public ConsulenteEsterno(String nome, double tariffaGiornaliera, String agenzia, int giorniLavorati) {
        super(nome, tariffaGiornaliera);
        this.agenzia = agenzia;
        this.giorniLavorati = giorniLavorati;
    }

    @Override
    public double calcolaStipendio() {
        return getStipendioBase() * giorniLavorati;
    }

    @Override
    public String toCSV() {
        return "CONSULENTE_ESTERNO," + getNome() + "," + getStipendioBase() + "," + agenzia + "," + giorniLavorati;
    }

    @Override
    public String toString() {
        return "[Consulente Esterno] " + super.toString() + " | Agenzia: " + agenzia + " | Giorni: " + giorniLavorati;
    }
}
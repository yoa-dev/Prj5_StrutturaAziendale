package model;

public class ConsulentePIva extends Dipendente {
    private String partitaIva;
    private int oreLavorate;

    public ConsulentePIva(String nome, double tariffaOraria, String partitaIva, int oreLavorate) {
        super(nome, tariffaOraria);
        this.partitaIva = partitaIva;
        this.oreLavorate = oreLavorate;
    }

    @Override
    public double calcolaStipendio() {
        return getStipendioBase() * oreLavorate;
    }

    @Override
    public String toCSV() {
        return "CONSULENTE_PIVA," + getNome() + "," + getStipendioBase() + "," + partitaIva + "," + oreLavorate;
    }

    @Override
    public String toString() {
        return "[Consulente P.Iva] " + super.toString() + " | P.IVA: " + partitaIva + " | Ore: " + oreLavorate;
    }
}
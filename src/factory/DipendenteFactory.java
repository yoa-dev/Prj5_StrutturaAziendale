package factory;

import model.Dipendente;

public abstract class DipendenteFactory {
    // Metodo factory astratto richiesto dalla traccia
    public abstract Dipendente creaDipendente(String[] campi);

    // Selettore statico per ottenere la factory corretta in base al tipo nel CSV
    public static DipendenteFactory getFactory(String tipo) {
        return switch (tipo.toUpperCase().trim()) {
            case "SVILUPPATORE" -> new SviluppatoreFactory();
            case "MANAGER" -> new ManagerFactory();
            case "CONSULENTE_ESTERNO" -> new ConsulenteEsternoFactory();
            case "CONSULENTE_PIVA" -> new ConsulentePIvaFactory();
            default -> throw new IllegalArgumentException("Tipo dipendente sconosciuto: " + tipo);
        };
    }
}
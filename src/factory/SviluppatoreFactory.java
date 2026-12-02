package factory;
import model.Dipendente;
import model.Sviluppatore;

public class SviluppatoreFactory extends DipendenteFactory {
    @Override
    public Dipendente creaDipendente(String[] campi) {
        String[] linguaggi = campi.length > 3 ? campi[3].split(";") : new String[0];
        return new Sviluppatore(campi[1], Double.parseDouble(campi[2]), linguaggi);
    }
}
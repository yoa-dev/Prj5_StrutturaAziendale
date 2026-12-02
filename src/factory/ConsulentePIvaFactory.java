package factory;
import model.ConsulentePIva;
import model.Dipendente;

public class ConsulentePIvaFactory extends DipendenteFactory {
    @Override
    public Dipendente creaDipendente(String[] campi) {
        return new ConsulentePIva(campi[1], Double.parseDouble(campi[2]), campi[3], Integer.parseInt(campi[4]));
    }
}
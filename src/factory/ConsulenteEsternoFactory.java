package factory;
import model.ConsulenteEsterno;
import model.Dipendente;

public class ConsulenteEsternoFactory extends DipendenteFactory {
    @Override
    public Dipendente creaDipendente(String[] campi) {
        return new ConsulenteEsterno(campi[1], Double.parseDouble(campi[2]), campi[3], Integer.parseInt(campi[4]));
    }
}

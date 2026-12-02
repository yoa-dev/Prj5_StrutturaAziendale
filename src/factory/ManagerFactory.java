package factory;
import model.Dipendente;
import model.Manager;

public class ManagerFactory extends DipendenteFactory {
    @Override
    public Dipendente creaDipendente(String[] campi) {
        String[] progetti = campi.length > 4 ? campi[4].split(";") : new String[0];
        return new Manager(campi[1], Double.parseDouble(campi[2]), Double.parseDouble(campi[3]), progetti);
    }
}
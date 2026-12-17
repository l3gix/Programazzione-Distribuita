package prenotaioneexpo;

import javax.ejb.Stateless;
import javax.enterprise.event.Observes;

@Stateless
public class Observer {

    public void notifica(@Observes Archivio a) {

        System.out.println("-> Stato in conflitto per la prenotazione "
                + a.getId() + " dopo la modifica!");
    }
}
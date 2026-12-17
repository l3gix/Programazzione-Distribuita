/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prenotaioneexpo;

import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

/**
 *
 * @author l3gix
 */
@Interceptor
@IncerceptionModifica
public class ModificaInterception {
    
        @Inject
    private ArchivioEJB ejb;

    @Inject
    private Event<Archivio> evento;

    @AroundInvoke
    public Object intercetta(InvocationContext ctx) throws Exception {

        int id = (int) ctx.getParameters()[0];

        Archivio a = ejb.findById(id);

        if (a == null) {
            return ctx.proceed();
        }

        // Stato prima della modifica
        String vecchioStato = a.getStato_prenotazione();

        // Esecuzione del metodo aggiornaStato()
        Archivio aggiornato = (Archivio) ctx.proceed();

        // Stato dopo la modifica
        String nuovoStato = aggiornato.getStato_prenotazione();

        if (nuovoStato.equals("confermata")) {

            System.out.println("-> Prenotazione dello stand "
                    + aggiornato.getNome_stand() + " confermata!");
        }

        if (vecchioStato.equals("confermata")
                && nuovoStato.equals("conflitto")) {

            evento.fire(aggiornato);
        }

        return aggiornato;
    }
}

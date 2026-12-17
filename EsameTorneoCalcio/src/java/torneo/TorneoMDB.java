/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

import javax.ejb.MessageDriven;
import javax.inject.Inject;
import javax.jms.JMSException;
import javax.jms.Message;

/**
 *
 * @author l3gix
 */
@MessageDriven(
        mappedName = "jms/Topic-Prodotti "
)
public class TorneoMDB 
{
    @Inject
    private TorneoEjb ejb;
    
    //Ricevimento dei messaggi 
    public void onMessage(Message message) throws JMSException
    {
        TorneoDTO t = message.getBody(TorneoDTO.class);
        ejb.aggiornaGoalSquadre(t.getId(), t.getGoal_casa(), t.getGoal_ospite());
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

import javax.annotation.Resource;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;
import javax.jms.JMSConnectionFactory;
import javax.jms.JMSContext;

/**
 *
 * @author l3gix
 */
@Interceptor
@GestionePartite
public class GestionePartiteInterception {
    
    @Inject
    private Event<String> event;
    
    
    @AroundInvoke
    public Object gestione(InvocationContext ic) throws Exception
    {
        String nomemetodo = ic.getMethod().getName();
        if(nomemetodo.equals("cambiaStatoPartite"))
        {
            int id = (int) ic.getParameters()[0];
            String stato =(String) ic.getParameters()[1];
            if(stato.equals("in corso")) System.out.println("Partita [" + id + "] iniziato !");
            else if(stato.equals("concluso")) 
            {
                event.fire(Integer.toString(id));
                
            }// System.out.println("Partita [" + id + "] conclusa !"); 
                
            
        }else if(nomemetodo.equals("aggiornaGoalSquadre")) 
        {
             int id = (int) ic.getParameters()[0];
             int goal_casa = (int) ic.getParameters()[1];
             int goal_ospite = (int) ic.getParameters()[2];
             System.out.println("Partita [" + id + "] risultato aggiornato a [" + goal_casa + "] - [" + goal_ospite + "]" );
        }
        return ic.proceed();
    }
}

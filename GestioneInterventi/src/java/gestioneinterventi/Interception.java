/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneinterventi;

import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

/**
 *
 * @author l3gix
 */
@UpdateInterception
@Interceptor
public class Interception {
    
    @Inject
    private Event<String> eventoarchivio;
    
    @AroundInvoke
    public Object update(InvocationContext ctx)  throws Exception
    {
        String nomemetod =  ctx.getMethod().getName();
        
        if(nomemetod.equals("updateStatoIntervento"))
        {
            String id = (String) ctx.getParameters()[0];
            String parametro = (String) ctx.getParameters()[1];
            if(parametro.equals("in lavorazione")) System.out.println("Intervento [" + id + "] in lavorazione");
            else if ( parametro.equals("completato")) eventoarchivio.fire(id);
        }
        if(nomemetod.equals("updateManodoperaERicambi")) 
        {
            String id = (String) ctx.getParameters()[0];
            String costi = (String) ctx.getParameters()[1];
            String ricambi = (String) ctx.getParameters()[2];
            System.out.println("Intervento [" + id + "] costi aggiornati a [" + costi + "] - [" + ricambi + "]");
            
        }
         return ctx.proceed();
    }
}

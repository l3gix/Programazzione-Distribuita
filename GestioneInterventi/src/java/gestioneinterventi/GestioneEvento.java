/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneinterventi;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.event.Observes;

/**
 *
 * @author l3gix
 */

@ApplicationScoped
public class GestioneEvento {
    
   public void gestioneEvento(@Observes String id)
   {
       System.out.println("Intervento ["+id+"] completato");
   }
    
}

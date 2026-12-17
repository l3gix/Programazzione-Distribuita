/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esametorneocalcioclients;

import java.util.List;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import torneo.Torneo;
import torneo.TorneoEjb;
import torneo.TorneoEjbRemote;

/**
 *
 * @author l3gix
 */
public class ClientEJB {
    public static void main(String args[]) throws NamingException
    {
        Context ctx = new InitialContext();
        TorneoEjbRemote ejb = (TorneoEjbRemote)ctx.lookup("");
        
        
        Torneo t = ejb.findById(1);
        System.out.println(t);
        
        List<Torneo> lista = ejb.findByStato("progammata");
        for(Torneo x : lista) System.out.println(x);
        
        System.out.println("Risualto partita" + t);
        
        
        
    }
}

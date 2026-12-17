/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejbclient;

import java.util.List;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import prenotaioneexpo.Archivio;
import prenotaioneexpo.PrenotazioneEJBRemote;

/**
 *
 * @author l3gix
 */
public class EjbClient {
    public static void main(String args[]) throws NamingException
    {
         Context ctx = new InitialContext();
         PrenotazioneEJBRemote ejb =(PrenotazioneEJBRemote) ctx.lookup("java:global/PrenotazioneExpo/ArchivioEJB!prenotaioneexpo.PrenotazioneEJBRemote");
        
         System.out.println(ejb.findById(1));
         
        List<Archivio> list = ejb.findByStato("conferma");
        for(Archivio x : list) System.out.println(x);
        
        ejb.aggiornaStato(1, "confermata");

        ejb.aggiornaStato(1, "conflitto");

    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface TorneoEjbRemote {
    
    public Torneo findById(int id);
    public List<Torneo> findNomeAlbitro(String nome);
    public List<Torneo> findByCategoriaTorneo(String categoria);
    public List<Torneo> findByStato(String stato);
    
    public Torneo registaPartite(Torneo t);
    public void cambiaStatoPartite(int id,String stato);
    public void aggiornaGoalSquadre(int id,int goal_casa,int goal_ospiti);
    public void associazionePartiteAlbitro(int id,String albitro);
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package prenotaioneexpo;

import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface PrenotazioneEJBRemote {
    
     Archivio creaPrenotazione(Archivio p);

    Archivio findById(int id);

    List<Archivio> findByNomeStand(String nome);

    List<Archivio> findByStato(String stato);

    List<Archivio> findAll();

    Archivio aggiornaStato(int id, String stato);

    void associaEspositore(int id, String nome);

    void incrementaInteressati(int id);

    List<Archivio> getSchedule();
    
}

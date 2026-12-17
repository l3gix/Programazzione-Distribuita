/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prenotaioneexpo;

import java.util.List;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 *
 * @author l3gix
 */
@Stateless
@LocalBean
@WebService

public class ArchivioEJB implements PrenotazioneEJBRemote{
   
    @Inject
    private EntityManager em;
    
    
   private boolean verificaConflitto(Archivio a) {

    List<Archivio> lista = findByStato("confermata");

    for (Archivio b : lista) {

        if (a.getId() != b.getId()
                
                && a.getPosizione_expo().equals(b.getPosizione_expo())
                
                && DateUtil.overlap(
                        a.getInizio_occ(),
                        a.getFine_occ(),
                        b.getInizio_occ(),
                        b.getFine_occ()
                )) {

            return true;
        }
    }

    return false;
}

    @Override
    public Archivio creaPrenotazione(Archivio p) {
        if(verificaConflitto(p)) return p;
        else {
            em.persist(p);
            return p;
        }
    }

    @Override
    public Archivio findById(int id) {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_By_ID,Archivio.class);
        query.setParameter("id", id);
        return query.getSingleResult();
    }

    @Override
    public List<Archivio> findByNomeStand(String nome) {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_BY_NOME_STAND,Archivio.class);
        query.setParameter("nome", nome);
        return query.getResultList();
    }

    @Override
    public List<Archivio> findByStato(String stato) {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_BY_STATO_PRENOTAZIONE, Archivio.class);
        query.setParameter("stato", stato);
        
        return query.getResultList();
    }

    @Override
    public List<Archivio> findAll() {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_ALL , Archivio.class);
        return query.getResultList();
    }

    @Override
    public Archivio aggiornaStato(int id, String stato) {
        Archivio a = findById(id);
        
    if (stato.equals("confermata") && verificaConflitto(a)) {

        a.setStato_prenotazione("conflitto");

        System.err.println("Errore: posizione già occupata!");

    } else {

        a.setStato_prenotazione(stato);
        em.merge(a);
    }

    return a;
    }

    @Override
    public void associaEspositore(int id, String nome) {
        Archivio a = findById(id);
        a.setNome_esp(nome);
        em.merge(a);
        
    }

    @Override
    @WebMethod
    public void incrementaInteressati(int id) {
        Archivio a = findById(id);
        a.setNumero_int(a.getNumero_int() + 1);
        em.merge(a);
        
    }

    @Override
    @WebMethod
    public List<Archivio> getSchedule() {
          List<Archivio> lista = findAll();
          lista.sort((a, b) -> DateUtil.parse(a.getInizio_occ())
                     .compareTo(DateUtil.parse(b.getInizio_occ())));
          
          return lista;

    }
    
    
   
}

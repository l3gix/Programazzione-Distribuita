/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneinterventi;

import java.util.List;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

/**
 *
 * @author l3gix
 */
@Stateless
@LocalBean
public class ArchivioEjb {
    
    @Inject
    private EntityManager em;
    
    
    public Archivio findById(int id)
    {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_BY_ID, Archivio.class).setParameter("id", id);
        return query.getSingleResult();
    }
    
    public Archivio save(Archivio a)
    {
        em.persist(a);
        return a;
    }
    
    public Archivio updateStatoIntervento(int id,String nuovoStato)
    {
        Archivio a = findById(id);
        a.setStato_intervento(nuovoStato);
        em.merge(a);
        return a;
    }
    
    public Archivio updateManodoperaERicambi(int id,float costo_manodopera,float costo_ricambi)
    {
        Archivio a = findById(id);
        a.setCosto_manodopera(costo_manodopera);
        a.setCosto_ricambi(costo_ricambi);
        em.merge(a);
        return a;
    }
    
    public Archivio associaIntervento(int id,String nome)
    {
        Archivio a = findById(id);
        a.setNome(nome);
        return em.merge(a);
    }
    
    
    public List<Archivio> findByName(String name)
    {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_BY_NAME, Archivio.class);
        query.setParameter("nome", name);
        return query.getResultList();
    }
    
    public List<Archivio> findByTipologiaManutenzione(String tipologia)
    {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_BY_TIPOLOGIA_MANUTENZIONE, Archivio.class);
        query.setParameter("manutenzione", tipologia);
        return query.getResultList();
    }
    
    public List<Archivio> findByStatoIntervento(String stato)
    {
        TypedQuery<Archivio> query = em.createNamedQuery(Archivio.FIND_BY_TIPOLOGIA_MANUTENZIONE , Archivio.class);
        query.setParameter("stato", stato);
        return query.getResultList();
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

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
public class TorneoEjb implements TorneoEjbRemote
{
    @Inject
    private EntityManager em;
    
    public Torneo findById(int id)
    {
        TypedQuery<Torneo> query = em.createNamedQuery(Torneo.FIND_BY_ID, Torneo.class);
        query.setParameter("id",id);
        return query.getSingleResult();
        
    }
    
    public List<Torneo> findNomeAlbitro(String nome)
    {
        TypedQuery<Torneo>  query = em.createNamedQuery(Torneo.FIND_BY_NOME_ALBITRO,Torneo.class);
        query.setParameter("nome_albitro", nome);
        return query.getResultList();
                
    }
    
    public List<Torneo> findByCategoriaTorneo(String categoria)
    {
        TypedQuery<Torneo> query = em.createNamedQuery(Torneo.FIND_BY_CATEGORIA_TORNEO,Torneo.class);
        query.setParameter("categoria_torneo", categoria);
        return query.getResultList();
    }
    
    public List<Torneo> findByStato(String stato)
    {
        TypedQuery<Torneo> query = em.createNamedQuery(Torneo.FIND_ALL_BY_STATO , Torneo.class);
        query.setParameter("stato",stato);
        return query.getResultList();
    }
    
    public Torneo registaPartite(Torneo t)
    {
        em.persist(t);
        return t;
    }
    
    public void cambiaStatoPartite(int id,String stato)
    {
        Torneo t = findById(id);
        t.setStato_partita(stato);
        em.merge(t);
    }
    
    public void aggiornaGoalSquadre(int id,int goal_casa,int goal_ospiti)
    {
        Torneo t = findById(id);
        t.setGoal_squadra_casa(goal_casa);
        t.setGoal_squdra_ospite(goal_ospiti);
        em.merge(t);
    }
    
    public void associazionePartiteAlbitro(int id,String albitro)
    {
        Torneo t = findById(id);
        t.setNome_albrito(albitro);
        em.merge(t);
    }
    

    
}

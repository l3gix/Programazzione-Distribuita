/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beershop;

import java.util.List;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.event.Event;
import javax.enterprise.inject.Stereotype;
import javax.inject.Inject;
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
public class BeerShopEJB implements BeerShopEJBRemote
{
    
    @Inject
    private EntityManager em;
    
    public BeerShop save(BeerShop b)
    {
        em.persist(b);
        return b;
    }
    
    public BeerShop update(BeerShop b)
    {
        em.merge(b);
        return b;
    }
    
    public BeerShop remove(BeerShop b)
    {
        em.remove(b);
        return b;
    }
    
    public BeerShop findById(int id)
    {   
        TypedQuery<BeerShop> query = em.createNamedQuery(BeerShop.FIND_BY_ID, BeerShop.class);
        query.setParameter("id", id);
        return query.getSingleResult();
    }
    
    @CountInvocations
    @Override
    public List<BeerShop> findBeerShopByRegione(String regione) {
        TypedQuery<BeerShop> query = em.createNamedQuery(BeerShop.FIND_BY_REGIONE,BeerShop.class);
        query.setParameter("regione", regione);
        return query.getResultList();
    }

    @Override
    public List<BeerShop> findBeerShopByBirreAnalcolicheBetterBirreAnalcoliche() {
        TypedQuery<BeerShop> query = em.createNamedQuery(BeerShop.FIND_BY_ALCOLIC_BETTER_ANALCOLIC,BeerShop.class);
        return query.getResultList();
    }
    
    @Inject
    private Event<BeerShop> event;
    
    public void changeNameDirector(int id,String newName)
    {
        BeerShop b = findById(id);
        b.setDirettore(newName);
        update(b);
        event.fire(b);
    }
}

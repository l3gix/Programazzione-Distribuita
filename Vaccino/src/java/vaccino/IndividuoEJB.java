/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vaccino;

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
public class IndividuoEJB implements VaccinoRemote
{
    @Inject
    private EntityManager em;
    
    public Individuo save(Individuo ind)
    {
        em.persist(ind);
        return ind;
    }
    
    public Individuo update(Individuo ind)
    {
        em.merge(ind);
        return ind;
    }
    
    public Individuo delete(Individuo ind)
    {
        em.remove(ind);
        return ind;
    }

    @Override
    public List<Individuo> findAllByContrattoCovid() {
        TypedQuery<Individuo> query = em.createNamedQuery(Individuo.FIND_ALL_BY_CONTRATTO_COVID, Individuo.class);
        return query.getResultList();
    }

    @Override
    public List<Individuo> findAllByDocentiAndEtaMinore() {
         TypedQuery<Individuo> query = em.createNamedQuery(Individuo.FIND_ALL_BY_ETA_FOR_DOCENTE, Individuo.class);
         query.setParameter("eta", 55);
        return query.getResultList();
    }

    @Override
    public List<Individuo> findAllByPensionatiAndInteressati() {
         TypedQuery<Individuo> query = em.createNamedQuery(Individuo.FIND_ALL_BY_CATEGORY_AND_INTERESSATI, Individuo.class);
         query.setParameter("categoria", "Pensionato");
        return query.getResultList();
    }
    
    
    
}

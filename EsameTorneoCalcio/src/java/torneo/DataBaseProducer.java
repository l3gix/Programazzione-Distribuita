/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.jboss.logging.annotations.Producer;

/**
 *
 * @author l3gix
 */

public class DataBaseProducer {
    
    @Produces
    @PersistenceContext(unitName ="") 
    private EntityManager em;
}

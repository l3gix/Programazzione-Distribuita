/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prenotaioneexpo;

import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author l3gix
 */
public class DataBaseProducer {
        
    @Produces
    @PersistenceContext(unitName ="PrenotazioneExpoPU") 
    private EntityManager em;
}

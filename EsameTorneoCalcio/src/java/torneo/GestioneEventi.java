/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

import javax.annotation.Resource;
import javax.enterprise.event.Observes;
import javax.inject.Inject;
import javax.jms.JMSConnectionFactory;
import javax.jms.JMSContext;
import javax.jms.Topic;

/**
 *
 * @author l3gix
 */
public class GestioneEventi {
    
    @Inject
    private TorneoEjb ejb;
     
    @Inject
    @JMSConnectionFactory("jms/ConnectionFactory")
    private JMSContext context;
    
    @Resource(lookup = "jms/Topic-Concluse")
    private Topic topic;
    
    public void gestioneEventi(@Observes String id)
    {
        System.out.println("Partita [" + id + "] conclusa !"); 
        Torneo t = ejb.findById(Integer.parseInt(id));
        TorneoDTO order = new TorneoDTO(t.getId(),t.getGoal_squadra_casa(),t.getGoal_squdra_ospite());
        context.createProducer().send(topic,order);
    }
}

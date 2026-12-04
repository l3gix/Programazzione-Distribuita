/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/MessageDrivenBean.java to edit this template
 */
package beershop;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.inject.Inject;
import javax.jms.Destination;
import javax.jms.JMSConnectionFactory;
import javax.jms.JMSContext;
import javax.jms.JMSException;
import javax.jms.JMSSessionMode;
import javax.jms.Message;
import javax.jms.MessageListener;

/**
 *
 * @author l3gix
 */
@MessageDriven(
       mappedName = "jms/Topic1"
       )
public class BeerShopMDB implements MessageListener {
    
    @Inject
    private BeerShopEJB ejb;
    
    @Inject
    @JMSConnectionFactory("jms/ConnectionFactory")
    @JMSSessionMode(JMSContext.AUTO_ACKNOWLEDGE)
    private JMSContext context;
    
    @Resource(lookup = "jms/Topic2")
    private Destination Topic;
    
    
    public BeerShopMDB() {
    }
    
    @Override
    public void onMessage(Message message) {
        try {
            BeerShopDTO order = message.getBody(BeerShopDTO.class);
            System.out.println("Messaggio arrivato " + order);
            BeerShop b = ejb.findById(order.getId());
            b.setVenditeBirreAlcoliche(b.getVenditeBirreAlcoliche() + order.getNumerovendite());
            ejb.update(b);
            sendPrintMessage();
        } catch (JMSException ex) {
            Logger.getLogger(BeerShopMDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
     public void sendPrintMessage()
        {
            context.createProducer().send(Topic, "BeerShop Aggiornato");
        }
    
}

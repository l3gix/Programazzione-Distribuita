/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/MessageDrivenBean.java to edit this template
 */
package prenotaioneexpo;

import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.EJBException;
import javax.ejb.MessageDriven;
import javax.inject.Inject;
import javax.jms.Destination;
import javax.jms.JMSConnectionFactory;
import javax.jms.JMSContext;
import javax.jms.JMSException;
import javax.jms.JMSSessionMode;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.Topic;
/**
 *
 * @author l3gix
 */
@MessageDriven( 
    mappedName = "jms/Topic1"
)
public class ArchivioMDB implements MessageListener {
    
    
    @Inject
    private ArchivioEJB ejb;

    @Inject
    @JMSConnectionFactory("jms/ConnectionFactory")
    @JMSSessionMode(JMSContext.AUTO_ACKNOWLEDGE)
    private JMSContext context;
    
    @Resource(lookup = "jms/Topic2")
    private Destination Topic;

    public ArchivioMDB() {
    }
    
    @Override
    public void onMessage(Message message) {
        
        
        try {

            ArchivioDTO dto = message.getBody(ArchivioDTO.class);

            Archivio a = ejb.aggiornaStato(
                    dto.getId(),
                    dto.getStato()
            );
            
            System.out.println(a);

            if (a != null) {

                context.createProducer().send(Topic,
                    "-> Stato della prenotazione "
                    + a.getId()
                    + " aggiornato a: "
                    + a.getStato_prenotazione() + "!");
            }

        } catch (JMSException e) {
            throw new EJBException(e);
        }
    }
    
}

package esametorneocalcioclients;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.MapMessage;
import javax.jms.JMSException;

public class PartitaListener implements MessageListener {

    @Override
    public void onMessage(Message message) {

        try {

            TorneoDTO msg = message.getBody(TorneoDTO.class);

            System.out.println("Partita " + msg.getId() +
                    ": " + msg.getGoal_casa() + "-" + msg.getGoal_ospite());

        } catch (JMSException e) {
            e.printStackTrace();
        }
    }
}
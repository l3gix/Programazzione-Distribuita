package esametorneocalcioclients;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.JMSConsumer;
import javax.jms.JMSContext;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Scanner;

public class ClientJMSReceiver {

    public static void main(String[] args) throws Exception {

        Context ctx = new InitialContext();

        ConnectionFactory cf = (ConnectionFactory)
                ctx.lookup("jms/javaee7/ConnectionFactory");

        Destination topicPartite = (Destination)
                ctx.lookup("jms/javaee7/Topic-Partite");

        Destination topicConcluse = (Destination)
                ctx.lookup("jms/javaee7/Topic-Concluse");

        try (JMSContext context = cf.createContext()) {

            JMSConsumer consumer1 =
                    context.createConsumer(topicPartite);

            JMSConsumer consumer2 =
                    context.createConsumer(topicConcluse);

            consumer1.setMessageListener(new PartitaListener());

            consumer2.setMessageListener(new PartitaListener());

           
        }
    }
}
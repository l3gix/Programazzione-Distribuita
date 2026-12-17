/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esercizio0jms;
import java.util.Date;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.jms.Destination;
import javax.jms.ConnectionFactory;
import javax.jms.JMSContext;

/**
 *
 * @author l3gix
 */
public class OrderConsumer {
    public static void main(String[] args) throws NamingException {

     // Gets the JNDI context
     Context jndiContext = new InitialContext();

     // Looks up the administered objects
     ConnectionFactory connectionFactory = (ConnectionFactory) jndiContext.lookup("jms/javaee7/ConnectionFactory");
     Destination topic = (Destination) jndiContext.lookup("jms/javaee7/Topic");

     // Loops to receive the messages
     System.out.println("\nInfinite loop. Waiting for a message...");
     try (JMSContext jmsContext = connectionFactory.createContext()) {
     while (true) {
         OrderDTO order = jmsContext.createConsumer(topic).receiveBody(OrderDTO.class);
         System.out.println("Order received: " + order);
     }
     }
 }
}

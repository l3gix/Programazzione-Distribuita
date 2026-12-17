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
public class OrderProducer {
    public static void main(String[] args) throws NamingException {
    // Creates an orderDto with a total amount parameter
    float value = (float) 10.0;
    Float totalAmount = Float.valueOf(10);
    OrderDTO order = new OrderDTO(1234l, new Date(), "Serge Gainsbourg", totalAmount);

    // Gets the JNDI context
    Context jndiContext = new InitialContext();

    // Looks up the administered objects
    ConnectionFactory connectionFactory = (ConnectionFactory) jndiContext.lookup("jms/javaee7/ConnectionFactory");
    Destination topic = (Destination) jndiContext.lookup("jms/javaee7/Topic");

    try (JMSContext jmsContext = connectionFactory.createContext()) {
    // Sends an object message to the topic
    jmsContext.createProducer().setProperty("orderAmount", totalAmount).send(topic, order);
    System.out.println("\nOrder sent : " + order.toString());
    }
 }
}

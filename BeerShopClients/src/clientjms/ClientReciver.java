/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientjms;

import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.JMSContext;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 *
 * @author l3gix
 */
public class ClientReciver {
     public static void main(String args[]) throws NamingException
    {
        Context ctx = new InitialContext();
        
        ConnectionFactory connectionalFactory = (ConnectionFactory) ctx.lookup("jms/ConnectionFactory");
        Destination topic = (Destination) ctx.lookup("jms/Topic2");
        
        
       try (JMSContext jmsContext = connectionalFactory.createContext()) {
         while (true) {
         String message = jmsContext.createConsumer(topic).receiveBody(String.class);
         System.out.println("Order received: " + message);
     }
     }
 }
    
}

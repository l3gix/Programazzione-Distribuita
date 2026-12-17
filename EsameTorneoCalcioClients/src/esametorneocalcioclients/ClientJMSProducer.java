/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esametorneocalcioclients;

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
public class ClientJMSProducer {
    public static void main(String args[]) throws NamingException
    {
        Context ctx = new InitialContext();
        
        ConnectionFactory connectionalFactory = (ConnectionFactory) ctx.lookup("jms/ConnectionFactory");
        Destination topic = (Destination) ctx.lookup("jms/Topic1");
        
        TorneoDTO order = new TorneoDTO(1,2,2);
        
        try(JMSContext jmsctx = connectionalFactory.createContext())
        {
            jmsctx.createProducer().send(topic, order);
        }
    }
}

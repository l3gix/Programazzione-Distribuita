/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hellowordejbclient;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import helloword.HelloWordEJBRemote;
/**
 *
 * @author l3gix
 */
public class HelloWordEJBClient {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws NamingException {
        Context ctx = new InitialContext();
        HelloWordEJBRemote bean = (HelloWordEJBRemote) ctx.lookup(
        "java:global/HelloWordEJB/HelloWordEJB!helloword.HelloWordEJBRemote"
        );

        String risultato = bean.sayHello("Michele");

        System.out.println(risultato);
    }
    
}

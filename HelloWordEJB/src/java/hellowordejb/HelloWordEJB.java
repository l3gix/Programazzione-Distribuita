/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hellowordejb;

import javax.ejb.Stateless;
import helloword.HelloWordEJBRemote;

/**
 *
 * @author l3gix
 */
@Stateless
public class HelloWordEJB implements HelloWordEJBRemote{
    
    @Override
    public String sayHello(String name)
    {
        return "ciao : " + name;
    }
}

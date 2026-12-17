/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package helloword;

import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface HelloWordEJBRemote {
    String sayHello(String name);
}

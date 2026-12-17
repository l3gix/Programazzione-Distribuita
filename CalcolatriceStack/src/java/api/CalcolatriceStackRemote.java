/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package api;

import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface CalcolatriceStackRemote 
{
    void push(int n);
    void sum();
    void sub();
    void multiply();
    float pop();
}

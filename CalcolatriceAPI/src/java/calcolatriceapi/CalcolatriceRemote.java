/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package calcolatriceapi;

import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface CalcolatriceRemote {
    float add(float n1,float n2);
    float sub(float n1,float n2);
    float multiply(float n1,float n2);
    int count();
}

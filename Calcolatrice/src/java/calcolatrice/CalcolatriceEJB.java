/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calcolatrice;

import javax.ejb.Stateful;
import calcolatriceapi.CalcolatriceRemote;
import javax.ejb.Singleton;

/**
 *
 * @author l3gix
 */
@Singleton
public class CalcolatriceEJB implements CalcolatriceRemote
{
    
    private int count = 0;

    @Override
    public float add(float n1, float n2) {
        count++;
        return n1 + n2;
    }

    @Override
    public float sub(float n1, float n2) {
        count++;
        return n1 - n2;
    }

    @Override
    public float multiply(float n1, float n2) {
        count++;
        return n1 * n2;
    }
    
     @Override
    public int count()
    {
        return count;
    }
    
    
}

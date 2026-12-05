/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beershop;

import javax.enterprise.event.Observes;

/**
 *
 * @author l3gix
 */
public class NoficatyEventBeerShop {
    
    public void notify(@Observes BeerShop beershop)
    {
        System.out.println("New capo" + beershop);
    }
}

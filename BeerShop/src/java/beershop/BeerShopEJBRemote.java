/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package beershop;

import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author l3gix
 */
@Remote
public interface BeerShopEJBRemote 
{
    List<BeerShop> findBeerShopByRegione(String regione);
    List<BeerShop> findBeerShopByBirreAnalcolicheBetterBirreAnalcoliche();
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientEJB;

import beershop.BeerShop;
import beershop.BeerShopEJBRemote;
import java.util.List;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 *
 * @author l3gix
 */
public class ClientEJB 
{
    private static BeerShopEJBRemote ejb;
    
    public static void main(String args[]) throws NamingException
    {
        Context ctx = new InitialContext();
        ejb = (BeerShopEJBRemote) ctx.lookup("java:global/BeerShop/BeerShopEJB!beershop.BeerShopEJBRemote");
        printByRegione("Campania");
        printDrunkPeopleShop();
    }
    
    public static void printByRegione(String regione)
    {
        List<BeerShop> list = ejb.findBeerShopByRegione(regione);
        for(BeerShop x : list) System.out.println(x);
    }
    
    public static void printDrunkPeopleShop()
    {
        List<BeerShop> list = ejb.findBeerShopByBirreAnalcolicheBetterBirreAnalcoliche();
        for(BeerShop x : list) System.out.println(x);
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package beershopclientwebservice;

/**
 *
 * @author l3gix
 */
public class BeerShopClientWebService {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        BeerShopEJBService service = new BeerShopEJBService();
        BeerShopEJB port = service.getBeerShopEJBPort();
        
        port.changeNameDirector(1, "pippo");
    }
    
}

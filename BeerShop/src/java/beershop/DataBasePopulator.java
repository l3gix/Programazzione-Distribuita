/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beershop;

import javax.annotation.PostConstruct;
import javax.annotation.sql.DataSourceDefinition;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.inject.Inject;

/**
 *
 * @author l3gix
 */
@Singleton
@Startup
@DataSourceDefinition(
    className ="org.apache.derby.jdbc.EmbeddedDataSource", name ="java:global/jdbc/BeerShopDataSource",
    user ="pippo",
    password ="pippo",
    databaseName ="BeerShopDB",
    properties = {"connectionAttributes=;create=true"} 
)
public class DataBasePopulator 
{
    @Inject
    private BeerShopEJB ejb;
    
    @PostConstruct
    public void init()
    {
        BeerShop b1 = new BeerShop(1, "BeviBene", "John Budweiser",
        430015, 132210, "Napoli", "Napoli", "Campania");

        BeerShop b2 = new BeerShop(2, "BirraESaiCosaBevi", "Nanni Moretti",
        640000, 212133, "Roma", "Roma", "Lazio");

        BeerShop b3 = new BeerShop(3, "BirreOggi", "Pasquale Poretti",
        345941, 615231, "Cernusco", "Milano", "Lombardia");
        
        ejb.save(b1);
        ejb.save(b2);
        ejb.save(b3);
    }
    
}

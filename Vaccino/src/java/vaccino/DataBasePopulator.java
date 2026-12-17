/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vaccino;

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
    className ="org.apache.derby.jdbc.EmbeddedDataSource", name ="java:global/jdbc/VaccinoDataSource",
    user ="pippo",
    password ="pippo",
    databaseName ="VaccinoDB",
    properties = {"connectionAttributes=;create=true"} 
)
public class DataBasePopulator 
{
    @Inject
    private IndividuoEJB ejb;
    
    @PostConstruct
    public void init()
    {
            Individuo i1 = new Individuo(
            1, "Rossi", "Mario", "Docente",
            45, "M", 1, true, "si", "media"
        );

        Individuo i2 = new Individuo(
            2, "Esposito", "Anna", "Pensionato",
            72, "F", 3, false, "no", "media"
        );

        Individuo i3 = new Individuo(
            3, "Russo", "Luca", "Pensionato",
            68, "M", 2, true, "si", "alta"
        );

        ejb.save(i1);
        ejb.save(i2);
        ejb.save(i3);
    }
    
    
}

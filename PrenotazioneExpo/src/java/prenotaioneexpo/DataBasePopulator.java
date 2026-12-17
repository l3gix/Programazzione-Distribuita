/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prenotaioneexpo;

import javax.annotation.PostConstruct;
import javax.annotation.sql.DataSourceDefinition;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.inject.Inject;
import javax.persistence.EntityManager;

/**
 *
 * @author l3gix
 */
@Singleton
@Startup
@DataSourceDefinition(
    className ="org.apache.derby.jdbc.EmbeddedDataSource", name ="java:global/jdbc/PrenotazioneExpoDataSource",
    user ="pippo",
    password ="pippo",
    databaseName ="PrenotazioneExpoDB",
    properties = {"connectionAttributes=;create=true"} 
)
public class DataBasePopulator {
    
    @Inject
    private ArchivioEJB ejb;
    
    
    @PostConstruct
    public void init()
    {
               Archivio a1 = new Archivio(
                "Samsung",
                "A1",
                "2025-06-10T09:00",
                "2025-06-10T12:00",
                "2025-06-01T08:00",
                "confermata",
                "Samsung Italia",
                15
        );

        Archivio a2 = new Archivio(
                "Apple",
                "A1",
                "2025-06-10T11:00",
                "2025-06-10T13:00",
                "2025-06-01T09:00",
                "confermata",
                "Apple Italia",
                25
        );

        Archivio a3 = new Archivio(
                "Sony",
                "A2",
                "2025-06-10T08:00",
                "2025-06-10T11:00",
                "2025-06-01T10:00",
                "confermata",
                "Sony Italia",
                10
        );

        Archivio a4 = new Archivio(
                "LG",
                "A1",
                "2025-06-10T12:00",
                "2025-06-10T15:00",
                "2025-06-01T11:00",
                "confermata",
                "LG Italia",
                5
        );

        Archivio a5 = new Archivio(
                "Microsoft",
                "B1",
                "2025-06-10T15:00",
                "2025-06-10T18:00",
                "2025-06-01T12:00",
                "confermata",
                "Microsoft Italia",
                30
        );

        Archivio a6 = new Archivio(
                "Nintendo",
                "A2",
                "2025-06-10T09:00",
                "2025-06-10T10:00",
                "2025-06-01T13:00",
                "confermata",
                "Nintendo Italia",
                40
        );

        ejb.creaPrenotazione(a1);
        ejb.creaPrenotazione(a2);
        ejb.creaPrenotazione(a3);
        ejb.creaPrenotazione(a4);
        ejb.creaPrenotazione(a5);
        ejb.creaPrenotazione(a6);
    }
    
}

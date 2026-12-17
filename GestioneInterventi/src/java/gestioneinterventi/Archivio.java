/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestioneinterventi;

import static gestioneinterventi.Archivio.FIND_BY_ID;
import static gestioneinterventi.Archivio.FIND_BY_NAME;
import static gestioneinterventi.Archivio.FIND_BY_STATO_INTERVENTO;
import static gestioneinterventi.Archivio.FIND_BY_TIPOLOGIA_MANUTENZIONE;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;

/**
 *
 * @author l3gix
 */
@Entity
@NamedQueries ({
    @NamedQuery(name = FIND_BY_ID , query = "SELECT a FROM Archivio a WHERE a.id = :id" ),
    @NamedQuery(name = FIND_BY_NAME , query = "SELECT a FROM Archivio a WHERE a.nome = :nome"),
    @NamedQuery(name = FIND_BY_TIPOLOGIA_MANUTENZIONE , query = "SELECT a FROM Archivio a WHERE a.tip_manutenzione = :manutenzione"),
    @NamedQuery(name = FIND_BY_STATO_INTERVENTO , query = "SELECT a FROM Archivio a WHERE a.stato_intervento = :stato "),
})
public class Archivio implements Serializable {
    
    
    public static final String FIND_BY_ID = "Archivio.findbyid";
    public static final String FIND_BY_NAME = "Archivio.findbyname";
    public static final String FIND_BY_TIPOLOGIA_MANUTENZIONE = "Archivio.findbytipologiamanutenzione";
    public static final String FIND_BY_STATO_INTERVENTO = "Archivio.findbystatointervento";
    
    @Id@GeneratedValue
    private int id;
    private String nome;
    private String tip_manutenzione;
    private String targa;
    private String descrizione_intervento;
    private float costo_manodopera;
    private float costo_ricambi;
    private String data_ora;
    private String stato_intervento;

    public Archivio() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTip_manutenzione() {
        return tip_manutenzione;
    }

    public void setTip_manutenzione(String tip_manutenzione) {
        this.tip_manutenzione = tip_manutenzione;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getDescrizione_intervento() {
        return descrizione_intervento;
    }

    public void setDescrizione_intervento(String descrizione_intervento) {
        this.descrizione_intervento = descrizione_intervento;
    }

    public float getCosto_manodopera() {
        return costo_manodopera;
    }

    public void setCosto_manodopera(float costo_manodopera) {
        this.costo_manodopera = costo_manodopera;
    }

    public float getCosto_ricambi() {
        return costo_ricambi;
    }

    public void setCosto_ricambi(float costo_ricambi) {
        this.costo_ricambi = costo_ricambi;
    }

    public String getData_ora() {
        return data_ora;
    }

    public void setData_ora(String data_ora) {
        this.data_ora = data_ora;
    }

    public String getStato_intervento() {
        return stato_intervento;
    }

    public void setStato_intervento(String stato_intervento) {
        this.stato_intervento = stato_intervento;
    }

    @Override
    public String toString() {
        return "Archivio{" + "id=" + id + ", nome=" + nome + ", tip_manutenzione=" + tip_manutenzione + ", targa=" + targa + ", descrizione_intervento=" + descrizione_intervento + ", costo_manodopera=" + costo_manodopera + ", costo_ricambi=" + costo_ricambi + ", data_ora=" + data_ora + ", stato_intervento=" + stato_intervento + '}';
    }
    
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beershop;

import static beershop.BeerShop.FIND_ALL;
import static beershop.BeerShop.FIND_BY_ALCOLIC_BETTER_ANALCOLIC;
import static beershop.BeerShop.FIND_BY_ID;
import static beershop.BeerShop.FIND_BY_REGIONE;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author l3gix
 */
@NamedQueries({
    @NamedQuery(name = FIND_ALL , query = "SELECT b FROM BeerShop b" ),
    @NamedQuery(name = FIND_BY_REGIONE , query = "SELECT b FROM BeerShop b WHERE b.regione = :regione"),
    @NamedQuery(name = FIND_BY_ID , query = "SELECT b FROM BeerShop b WHERE b.idNegozio = :id"),
    @NamedQuery(name = FIND_BY_ALCOLIC_BETTER_ANALCOLIC , query = "SELECT b FROM BeerShop b WHERE b.venditeBirreAlcoliche > b.venditeBirreAnalcoliche"),
})
@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class BeerShop implements Serializable
{
    public static final String FIND_ALL = "BeerShop.findAll";
    public static final String FIND_BY_REGIONE = "BeerShop.findByRegione";
    public static final String FIND_BY_ID = "BeerShop.findById";
    public static final String FIND_BY_ALCOLIC_BETTER_ANALCOLIC = "BeerShop.findByAlcolicBetterAnalcolic";
    
    
    
    @Id
    private int idNegozio;
    private String nomeNegozio;
    private String direttore;
    private int venditeBirreAlcoliche;
    private int venditeBirreAnalcoliche;
    private String citta;
    private String provincia;
    private String regione;
    
    public BeerShop(){}

    public BeerShop(int idNegozio, String nomeNegozio, String direttore, int vediteBirreAlcoliche, int venditeBirreAnalcoliche, String citta, String provincia, String regione) {
        this.idNegozio = idNegozio;
        this.nomeNegozio = nomeNegozio;
        this.direttore = direttore;
        this.venditeBirreAlcoliche = vediteBirreAlcoliche;
        this.venditeBirreAnalcoliche = venditeBirreAnalcoliche;
        this.citta = citta;
        this.provincia = provincia;
        this.regione = regione;
    }
    
    

    public int getIdNegozio() {
        return idNegozio;
    }

    public void setIdNegozio(int idNegozio) {
        this.idNegozio = idNegozio;
    }

    public String getNomeNegozio() {
        return nomeNegozio;
    }

    public void setNomeNegozio(String nomeNegozio) {
        this.nomeNegozio = nomeNegozio;
    }

    public String getDirettore() {
        return direttore;
    }

    public void setDirettore(String direttore) {
        this.direttore = direttore;
    }

    public int getVenditeBirreAlcoliche() {
        return venditeBirreAlcoliche;
    }

    public void setVenditeBirreAlcoliche(int vediteBirreAlcoliche) {
        this.venditeBirreAlcoliche = vediteBirreAlcoliche;
    }

    public int getVenditeBirreAnalcoliche() {
        return venditeBirreAnalcoliche;
    }

    public void setVenditeBirreAnalcoliche(int venditeBirreAnalcoliche) {
        this.venditeBirreAnalcoliche = venditeBirreAnalcoliche;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getRegione() {
        return regione;
    }

    public void setRegione(String regione) {
        this.regione = regione;
    }

    @Override
    public String toString() {
        return "BeerShop{" + "idNegozio=" + idNegozio + ", nomeNegozio=" + nomeNegozio + ", direttore=" + direttore + ", venditeBirreAlcoliche=" + venditeBirreAlcoliche + ", venditeBirreAnalcoliche=" + venditeBirreAnalcoliche + ", citta=" + citta + ", provincia=" + provincia + ", regione=" + regione + '}';
    }
    
    
    
}

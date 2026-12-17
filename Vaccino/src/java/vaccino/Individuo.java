/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vaccino;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import static vaccino.Individuo.FIND_ALL;
import static vaccino.Individuo.FIND_ALL_BY_CATEGORY_AND_INTERESSATI;
import static vaccino.Individuo.FIND_ALL_BY_CONTRATTO_COVID;
import static vaccino.Individuo.FIND_ALL_BY_ETA_FOR_DOCENTE;

/**
 *
 * @author l3gix
 */
@Entity
@NamedQueries(
        {
            @NamedQuery(name = FIND_ALL_BY_CATEGORY_AND_INTERESSATI , query = "SELECT i FROM Individuo i WHERE i.categoria = :categoria AND i.ivaccino = 'si'" ),
            @NamedQuery(name = FIND_ALL_BY_ETA_FOR_DOCENTE , query = "SELECT i from Individuo i Where i.eta < :eta AND i.categoria = 'Docente' "),
            @NamedQuery(name = FIND_ALL_BY_CONTRATTO_COVID , query="SELECT i from Individuo i WHERE i.ccovid = true"),
            @NamedQuery(name = FIND_ALL , query="SELECT i from Individuo i "),
        })
public class Individuo implements Serializable
{
    public static final String FIND_ALL_BY_CATEGORY_AND_INTERESSATI = "Individuo.findAllByCategory";
    public static final String FIND_ALL_BY_ETA_FOR_DOCENTE = "Individuo.findAllByEta";
    public static final String FIND_ALL_BY_CONTRATTO_COVID = "Individuo.findAllByContrattoCovid";
    public static final String FIND_ALL = "Individuo.findAll";
    @Id
    private int id;
    private String cognome;
    private String nome;
    private String categoria;
    private int eta;
    private String genere;
    private int malattiepregresse;
    private boolean ccovid;
    private String ivaccino;
    private String priorità;
    
    public Individuo(){}

    public Individuo(int id, String cognome, String nome, String categoria, int eta, String genere, int malattiepregresse, boolean ccovid, String ivaccino, String priorità) {
        this.id = id;
        this.cognome = cognome;
        this.nome = nome;
        this.categoria = categoria;
        this.eta = eta;
        this.genere = genere;
        this.malattiepregresse = malattiepregresse;
        this.ccovid = ccovid;
        this.ivaccino = ivaccino;
        this.priorità = priorità;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public int getMalattiepregresse() {
        return malattiepregresse;
    }

    public void setMalattiepregresse(int malattiepregresse) {
        this.malattiepregresse = malattiepregresse;
    }

    public boolean isCcovid() {
        return ccovid;
    }

    public void setCcovid(boolean ccovid) {
        this.ccovid = ccovid;
    }

    public String getIvaccino() {
        return ivaccino;
    }

    public void setIvaccino(String ivaccino) {
        this.ivaccino = ivaccino;
    }

    public String getPriorità() {
        return priorità;
    }

    public void setPriorità(String priorità) {
        this.priorità = priorità;
    }
    
    
    
}

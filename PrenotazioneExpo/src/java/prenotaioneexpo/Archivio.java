/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prenotaioneexpo;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import static prenotaioneexpo.Archivio.FIND_ALL;
import static prenotaioneexpo.Archivio.FIND_BY_NOME_STAND;
import static prenotaioneexpo.Archivio.FIND_BY_STATO_PRENOTAZIONE;
import static prenotaioneexpo.Archivio.FIND_By_ID;

/**
 *
 * @author l3gix
 */
@Entity
@NamedQueries({
    @NamedQuery(name = FIND_By_ID , query = "SELECT a FROM Archivio a WHERE a.id = :id"),
    @NamedQuery(name = FIND_BY_NOME_STAND , query = "SELECT a FROM Archivio a WHERE a.nome_esp = :nome"),
    @NamedQuery(name = FIND_BY_STATO_PRENOTAZIONE , query = "SELECT a FROM Archivio a WHERE a.stato_prenotazione = :stato"),
    @NamedQuery(name = FIND_ALL , query = "SELECT a FROM Archivio a"),
})
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Archivio implements Serializable{
    
    public static final String FIND_By_ID = "Archivio.findbyid";
    public static final String FIND_BY_NOME_STAND = "Archivio.findbynomestand";
    public static final String FIND_BY_STATO_PRENOTAZIONE = "Archivio.findbystatoprenotazione";
    public static final String FIND_ALL = "Archivio.findAll";
    
    @Id @GeneratedValue
    private int id;
    private String nome_stand;
    private String posizione_expo;
    private String inizio_occ;
    private String fine_occ;
    private String data_prenotazione;
    private String stato_prenotazione;
    private String nome_esp;
    private int numero_int;
    
    public Archivio(){}

    public Archivio(int id, String nome_stand, String posizione_expo, String inizio_occ, String fine_occ, String data_prenotazione, String stato_prenotazione, String nome_esp, int numero_int) {
        this.id = id;
        this.nome_stand = nome_stand;
        this.posizione_expo = posizione_expo;
        this.inizio_occ = inizio_occ;
        this.fine_occ = fine_occ;
        this.data_prenotazione = data_prenotazione;
        this.stato_prenotazione = stato_prenotazione;
        this.nome_esp = nome_esp;
        this.numero_int = numero_int;
    }

    public Archivio(String nome_stand, String posizione_expo, String inizio_occ, String fine_occ, String data_prenotazione, String stato_prenotazione, String nome_esp, int numero_int) {
        this.nome_stand = nome_stand;
        this.posizione_expo = posizione_expo;
        this.inizio_occ = inizio_occ;
        this.fine_occ = fine_occ;
        this.data_prenotazione = data_prenotazione;
        this.stato_prenotazione = stato_prenotazione;
        this.nome_esp = nome_esp;
        this.numero_int = numero_int;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_stand() {
        return nome_stand;
    }

    public void setNome_stand(String nome_stand) {
        this.nome_stand = nome_stand;
    }

    public String getPosizione_expo() {
        return posizione_expo;
    }

    public void setPosizione_expo(String posizione_expo) {
        this.posizione_expo = posizione_expo;
    }

    public String getInizio_occ() {
        return inizio_occ;
    }

    public void setInizio_occ(String inizio_occ) {
        this.inizio_occ = inizio_occ;
    }

    public String getFine_occ() {
        return fine_occ;
    }

    public void setFine_occ(String fine_occ) {
        this.fine_occ = fine_occ;
    }

    public String getData_prenotazione() {
        return data_prenotazione;
    }

    public void setData_prenotazione(String data_prenotazione) {
        this.data_prenotazione = data_prenotazione;
    }

    public String getStato_prenotazione() {
        return stato_prenotazione;
    }

    public void setStato_prenotazione(String stato_prenotazione) {
        this.stato_prenotazione = stato_prenotazione;
    }

    public String getNome_esp() {
        return nome_esp;
    }

    public void setNome_esp(String nome_esp) {
        this.nome_esp = nome_esp;
    }

    public int getNumero_int() {
        return numero_int;
    }

    public void setNumero_int(int numero_int) {
        this.numero_int = numero_int;
    }
    
    
    
}

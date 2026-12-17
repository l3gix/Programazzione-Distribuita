/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package torneo;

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
@NamedQueries({
    @NamedQuery(name = Torneo.FIND_BY_ID , query = "SELECT t FROM Torneo t WHERE t.id := id"),
    @NamedQuery(name = Torneo.FIND_BY_NOME_ALBITRO , query = "SELECT t FROM Torneo t WHERE t.nome_albrito = :nome_albitro"),
    @NamedQuery(name = Torneo.FIND_BY_CATEGORIA_TORNEO , query = "SELECT t FROM Torneo t WHERE t.categoria_torneo = :categoria_torneo"),
    @NamedQuery(name = Torneo.FIND_ALL_BY_STATO , query = "SELECT t FROM torneo t WHERE t.stato_partita = :stato"),
    
})
public class Torneo implements Serializable{
    
    public static final String FIND_BY_ID = "Torneo.findbyid";
    public static final String FIND_BY_NOME_ALBITRO = "Torneo.findnynomealbitro";
    public static final String FIND_BY_CATEGORIA_TORNEO = "Torneo.findbycategoriatorneo";
    public static final String FIND_ALL_BY_STATO = "Torneo.findallbystatopartita";
    
    @Id @GeneratedValue
    private int id;
    private String nome_albrito;
    private String categoria_torneo;
    private String squadra_casa;
    private String squadra_ospite;
    private int goal_squadra_casa;
    private int goal_squdra_ospite;
    private String data_ora;
    private String stato_partita;
    
   public Torneo(){}

    @Override
    public String toString() {
        return "Torneo{" + "id=" + id + ", nome_albrito=" + nome_albrito + ", categoria_torneo=" + categoria_torneo + ", squadra_casa=" + squadra_casa + ", squadra_ospite=" + squadra_ospite + ", goal_squadra_casa=" + goal_squadra_casa + ", goal_squdra_ospite=" + goal_squdra_ospite + ", data_ora=" + data_ora + ", stato_partita=" + stato_partita + '}';
    }
   
   
   
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_albrito() {
        return nome_albrito;
    }

    public void setNome_albrito(String nome_albrito) {
        this.nome_albrito = nome_albrito;
    }

    public String getCategoria_torneo() {
        return categoria_torneo;
    }

    public void setCategoria_torneo(String categoria_torneo) {
        this.categoria_torneo = categoria_torneo;
    }

    public String getSquadra_casa() {
        return squadra_casa;
    }

    public void setSquadra_casa(String squadra_casa) {
        this.squadra_casa = squadra_casa;
    }

    public String getSquadra_ospite() {
        return squadra_ospite;
    }

    public void setSquadra_ospite(String squadra_ospite) {
        this.squadra_ospite = squadra_ospite;
    }

    public int getGoal_squadra_casa() {
        return goal_squadra_casa;
    }

    public void setGoal_squadra_casa(int goal_squadra_casa) {
        this.goal_squadra_casa = goal_squadra_casa;
    }

    public int getGoal_squdra_ospite() {
        return goal_squdra_ospite;
    }

    public void setGoal_squdra_ospite(int goal_squdra_ospite) {
        this.goal_squdra_ospite = goal_squdra_ospite;
    }

    public String getData_ora() {
        return data_ora;
    }

    public void setData_ora(String data_ora) {
        this.data_ora = data_ora;
    }

    public String getStato_partita() {
        return stato_partita;
    }

    public void setStato_partita(String stato_partita) {
        this.stato_partita = stato_partita;
    }
   
   
    
}

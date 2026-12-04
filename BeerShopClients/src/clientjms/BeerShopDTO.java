/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientjms;

import java.io.Serializable;

/**
 *
 * @author l3gix
 */
public class BeerShopDTO implements Serializable
{
    private int id;
    private int numerovendite;

    public BeerShopDTO(int id, int numerovendite) {
        this.id = id;
        this.numerovendite = numerovendite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumerovendite() {
        return numerovendite;
    }

    public void setNumerovendite(int numerovendite) {
        this.numerovendite = numerovendite;
    }
    
    
}

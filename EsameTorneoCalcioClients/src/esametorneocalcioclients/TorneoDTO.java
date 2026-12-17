/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esametorneocalcioclients;

import java.io.Serializable;

/**
 *
 * @author l3gix
 */
public class TorneoDTO implements Serializable
{
    private int id;
    private int goal_casa;
    private int goal_ospite;

    public TorneoDTO(int id, int goal_casa, int goal_ospite) {
        this.id = id;
        this.goal_casa = goal_casa;
        this.goal_ospite = goal_ospite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGoal_casa() {
        return goal_casa;
    }

    public void setGoal_casa(int goal_casa) {
        this.goal_casa = goal_casa;
    }

    public int getGoal_ospite() {
        return goal_ospite;
    }

    public void setGoal_ospite(int goal_ospite) {
        this.goal_ospite = goal_ospite;
    }
    
    
}

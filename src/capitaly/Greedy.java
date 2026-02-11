/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Represents a greedy player strategy in the Capitaly game.
 * Greedy players aggressively purchase properties and build houses whenever possible.
 * They prioritize expansion and development over financial security.
 * 
 * @author wolfd
 */
public class Greedy extends Player{

    /**
     * Constructs a new Greedy player with the specified name.
     * 
     * @param name the name of the greedy player
     */
    public Greedy(String name) {
        super(name, Strategy.GREEDY);
    }

    /**
     * Evaluates whether to purchase a property or build a house based on greedy strategy.
     * Buys properties and builds houses immediately when sufficient funds are available,
     * without maintaining a safety buffer.
     * 
     * @param p the property to consider for purchase or improvement
     * @throws IllegalArgumentException if the property is null
     */
    @Override
    public void considerPurchase(Property p) {
        if (p == null) throw new IllegalArgumentException("Property cannot be null");
        
        if (p.isOwned()) {
            if (p.getOwner() == this && !p.isHouseBuilt() && this.getCurrentBalance() >= Property.buildHousePrice) {
                p.buildHouse(this);
            }
        } 
        else if (this.getCurrentBalance() > Property.buyPrice){
            this.buyProperty(p);
        }
    }
    
}
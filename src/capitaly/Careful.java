/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Represents a careful player strategy in the Capitaly game.
 * Careful players only make purchases when they have at least twice the required amount.
 * They prioritize financial security over aggressive expansion.
 * 
 * @author wolfd
 */
public class Careful extends Player {
    
    /**
     * Constructs a new Careful player with the specified name.
     * 
     * @param name the name of the careful player
     */
    public Careful(String name) {
        super(name, Strategy.GREEDY);
    }

    /**
     * Evaluates whether to purchase a property or build a house based on careful strategy.
     * Only buys properties or builds houses when the player has at least twice the required amount.
     * 
     * @param p the property to consider for purchase or improvement
     * @throws IllegalArgumentException if the property is null
     */
    @Override
    public void considerPurchase(Property p) {
        if(p == null) throw new IllegalArgumentException("Property cannot be null");
        
        if (p.isOwned()) {
            if (p.getOwner() == this && !p.isHouseBuilt() && (this.getCurrentBalance()/2) >= Property.buildHousePrice) {
                p.buildHouse(this);
            }
        } 
        else if(this.getCurrentBalance()/2 >=  Property.buyPrice){
            this.buyProperty(p);
        }
    }
    
}
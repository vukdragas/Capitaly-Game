/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Represents a tactical player strategy in the Capitaly game.
 * Tactical players alternate between buying and skipping purchases every other turn.
 * This strategy balances aggression with financial conservation by purchasing only on alternating turns.
 * 
 * @author wolfd
 */
public class Tactical extends Player {
    private boolean skip;
    
    /**
     * Constructs a new Tactical player with the specified name.
     * 
     * @param name the name of the tactical player
     */
    public Tactical(String name) {
        super(name, Strategy.GREEDY);
        this.skip = false;
    }
    
    /**
     * Toggles the skip flag between true and false.
     * This alternates the player's purchase behavior between turns.
     */
    public void changeSkipValue(){
        if(skip) skip = false;
        else skip = true;
    }
    
    /**
     * Determines whether the player should make a purchase on the current turn.
     * Alternates between allowing and skipping purchases each time this method is called.
     * 
     * @return true if the player should buy, false if they should skip
     */
    public boolean shouldPlayerBuy(){
        this.changeSkipValue();
        return !skip;
    }

    /**
     * Evaluates whether to purchase a property or build a house based on tactical strategy.
     * Only makes purchases on alternating turns when sufficient funds are available.
     * 
     * @param p the property to consider for purchase or improvement
     * @throws IllegalArgumentException if the property is null
     */
    @Override
    public void considerPurchase(Property p) {
    if (p == null) throw new IllegalArgumentException("Property cannot be null");

        if (p.isOwned()) {
            if (p.getOwner() == this && !p.isHouseBuilt() && this.getCurrentBalance() >= Property.buildHousePrice && this.shouldPlayerBuy()) {
                p.buildHouse(this);
            }
        } 
        else if(this.getCurrentBalance() >= Property.buyPrice && this.shouldPlayerBuy()){
            this.buyProperty(p);
        }
    }
    
}
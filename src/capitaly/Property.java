/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Represents a Property field on the game board.
 * Properties can be purchased by players and developed with houses to increase rental income.
 * When players land on owned properties, they must pay rent to the owner.
 * 
 * @author wolfd
 */
public class Property extends Field {
    /** The price to purchase an unowned property */
    public static final int buyPrice = 1000;
    
    /** The price to build a house on an owned property */
    public static final int buildHousePrice = 4000;
    
    /** The rent amount for a property without a house */
    public static final int payPrice = 500;
    
    /** The rent amount for a property with a house */
    public static final int payHousePrice = 2000;

    private boolean hasHouse;
    private Player owner;
    
    /**
     * Constructs a new Property field that is unowned and without a house.
     */
    public Property(){
        super(FieldType.PROPERTY);
        hasHouse = false;
        owner = null;
    }
    
    /**
     * Returns the current owner of this property.
     * 
     * @return the player who owns this property, or null if unowned
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Sets the owner of this property.
     * 
     * @param o the player who will own this property
     * @throws IllegalArgumentException if the player is null
     */
    public void setOwner(Player o) {
        if(o == null) throw new IllegalArgumentException("Passed owner does not exist");
        this.owner = o;
    }

    /**
     * Checks if this property is currently owned by any player.
     * 
     * @return true if the property has an owner, false otherwise
     */
    public boolean isOwned() {
        return owner != null;
    }
    
    /**
     * Checks if a house has been built on this property.
     * 
     * @return true if the property has a house, false otherwise
     */
    public boolean isHouseBuilt(){return this.hasHouse;}
    
    /**
     * Builds a house on this property, deducting the build cost from the owner.
     * 
     * @param o the player building the house (must be the current owner)
     */
    public void buildHouse(Player o){
        o.deductMoney(Property.buildHousePrice);
        this.hasHouse = true;
        this.owner = o;
    }
    
    /**
     * Resets the property ownership, making it unowned and removing any house.
     * Used when a player goes bankrupt.
     */
    public void resetOwnership() {
        this.owner = null;
        this.hasHouse = false;
    }

    /**
     * Executes the Property field action when a player steps on it.
     * If unowned, allows the player to consider purchasing it.
     * If owned by another player, collects rent based on whether a house is built.
     * 
     * @param player the player who stepped on the property
     * @throws IllegalArgumentException if the player is null
     */
    @Override
    public void onStep(Player player) {
        if (player == null) throw new IllegalArgumentException("Passed player is null");
        
        if (!this.isOwned()) {
            player.considerPurchase(this);
        } 
        else if (owner != player) {
            if (hasHouse) player.payOwner(owner, payHousePrice);
            else player.payOwner(owner, payPrice);
        }
    }
    
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

import java.util.ArrayList;
import java.util.List;
/**
 * Abstract base class representing a player in the Capitaly game.
 * Defines the common structure and behavior for all player types.
 * Each player has a name, strategy, balance, properties, and position on the board.
 * 
 * @author wolfd
 */
public abstract class Player {
    private String name;
    private Strategy strategy;
    public static final int startingBalance = 10000;
    private int currentBalance;
    private List<Property> ownedProperties;
    private int currentPosition;

    /**
     * Constructs a new player with the specified name and strategy.
     * 
     * @param name the name of the player
     * @param strategy the strategy type of the player
     * @throws IllegalArgumentException if name is null or empty
     */
    public Player(String name, Strategy strategy) {
        if(name == null || name.equals("")) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
        this.strategy = strategy;
        this.currentBalance = startingBalance;
        this.ownedProperties = new ArrayList<>();
        this.currentPosition = 0;
    }
    
    /**
     * Moves the player forward by the specified number of steps on the board.
     * The movement wraps around when reaching the end of the board.
     * 
     * @param steps the number of steps to move (1-6)
     * @param boardSize the total number of fields on the board
     * @throws IllegalArgumentException if steps are invalid or board size is non-positive
     */
    public void move(int steps, int boardSize) {
        if(steps > 6 || steps < 1 || boardSize <= 0) throw new IllegalArgumentException("Invalid number of steps or size of the board");
        currentPosition = (currentPosition + steps) % boardSize;
    }

    /**
     * Returns the player's name.
     * 
     * @return the name of the player
     */
    public String getName() {
        return name;
    }
    
    /**
     * Checks if the player is still actively playing the game.
     * A player is considered playing if they have a positive balance.
     * 
     * @return true if the player has money remaining, false otherwise
     */
    public boolean isPlaying() {
        return currentBalance > 0;
    }

    /**
     * Returns the player's current balance.
     * 
     * @return the current balance of the player
     */
    public int getCurrentBalance() {
        return currentBalance;
    }

    /**
     * Returns the list of properties owned by the player.
     * 
     * @return a list of properties owned by the player
     */
    public List<Property> getOwnedProperties() {
        return ownedProperties;
    }
    
    /**
     * Returns the number of properties owned by the player.
     * 
     * @return the count of owned properties
     */
    public int propertySize(){
        return ownedProperties.size();
    }
        
    /**
     * Purchases a property by deducting the buy price and adding it to owned properties.
     * 
     * @param p the property to purchase
     * @throws IllegalArgumentException if the property is null
     */
    public void buyProperty(Property p){
        if (p == null) throw new IllegalArgumentException("Property player wants to buy cannot be null");
        this.deductMoney(Property.buyPrice);
        this.ownedProperties.add(p);
        p.setOwner(this);
    }

    /**
     * Returns the player's current position on the board.
     * 
     * @return the current board position
     */
    public int getCurrentPosition() {
        return currentPosition;
    }
    
    /**
     * Adds money to the player's balance.
     * 
     * @param amount the amount of money to receive
     */
    public void receiveMoney(int amount){ this.currentBalance += amount;}
    
    /**
     * Deducts money from the player's balance.
     * 
     * @param amount the amount of money to deduct
     */
    public void deductMoney(int amount) { this.currentBalance -= amount;}
    
    /**
     * Pays another player a specified amount.
     * If the player doesn't have enough money, pays their remaining balance and goes bankrupt.
     * 
     * @param o the owner/player to pay
     * @param amount the amount to pay
     */
    public void payOwner(Player o, int amount){
        if(amount <= this.currentBalance){
            o.receiveMoney(amount);
            this.deductMoney(amount);
        }
        else{
            o.receiveMoney(this.currentBalance);
            this.deductMoney(this.currentBalance);
            this.goBankrupt();
        }  
    }
    
    /**
     * Handles player bankruptcy by resetting all owned properties and clearing the property list.
     */
    public void goBankrupt() {
        for (Property property : ownedProperties) {
            property.resetOwnership();
        }
        ownedProperties.clear();
    }
    
    /**
     * Abstract method for evaluating property purchase decisions.
     * Must be implemented by concrete player strategy subclasses.
     * 
     * @param p the property to consider for purchase
     */
    public abstract void considerPurchase(Property p);
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Represents a Service field on the game board.
 * When a player lands on a Service field, they must pay a specified amount to the bank.
 * This field represents costs or fees that players encounter during the game.
 * 
 * @author wolfd
 */
public class Service extends Field {
    private final int amount;
    
    /**
     * Constructs a Service field with the specified fee amount.
     * 
     * @param a the amount of money players must pay when landing on this field
     * @throws IllegalArgumentException if the amount is negative
     */
    public Service(int a){
        super(FieldType.SERVICE);
        if(a < 0) throw new IllegalArgumentException("Amount to be paid to bank cannot be less then 0");
        this.amount = a;
    }

    /**
     * Returns the fee amount for this Service field.
     * 
     * @return the amount of money players must pay when landing on this field
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Executes the Service field action when a player steps on it.
     * The player pays the specified amount to the bank.
     * 
     * @param player the player who stepped on the Service field
     * @throws IllegalArgumentException if the player is null
     */
    @Override
    public void onStep(Player player) {
        if (player == null) throw new IllegalArgumentException("Passed player is null");
        player.deductMoney(amount);
    }
    
}
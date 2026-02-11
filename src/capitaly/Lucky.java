/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Represents a Lucky field on the game board.
 * When a player lands on a Lucky field, they receive a specified amount of money.
 * This field provides financial benefits to players who land on it.
 * 
 * @author wolfd
 */
public class Lucky extends Field{
    private final int amount;
    
    /**
     * Constructs a Lucky field with the specified reward amount.
     * 
     * @param a the amount of money players receive when landing on this field
     * @throws IllegalArgumentException if the amount is negative
     */
    public Lucky(int a){
        super(FieldType.LUCKY);
        if(a < 0) throw new IllegalArgumentException("Amount to be paid to bank cannot be less then 0");
        this.amount = a;
    }

    /**
     * Returns the reward amount for this Lucky field.
     * 
     * @return the amount of money players receive when landing on this field
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Executes the Lucky field action when a player steps on it.
     * The player receives the specified amount of money.
     * 
     * @param player the player who stepped on the Lucky field
     * @throws IllegalArgumentException if the player is null
     */
    @Override
    public void onStep(Player player) {
        if (player == null) throw new IllegalArgumentException("Passed player is null");
        player.receiveMoney(amount);
    }
}
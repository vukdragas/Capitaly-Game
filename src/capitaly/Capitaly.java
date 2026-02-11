/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package capitaly;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main game class for the Capitaly game.
 * Manages the game board, players, dice rolls, and game flow.
 * 
 * @author wolfd
 */
public class Capitaly {
    private Board board;
    private List<Player> players;
    private List<Integer> diceRolls;
    private int nextDice;
    
    /**
     * Constructs a new Capitaly game with empty board, players list, and dice rolls.
     */
    public Capitaly(){
        board = new Board();
        players = new ArrayList<>();
        diceRolls = new ArrayList<>();
        nextDice = 0;
    }

    /**
     * Starts the Capitaly game by reading game configuration from a file.
     * Processes fields, players, and dice rolls from the file and runs the game simulation.
     * 
     * @param fname the filename containing game configuration data
     */
    public void startGame(String fname) {
        try(Scanner sc = new Scanner(new File(fname))){
            int n = sc.nextInt();
            sc.nextLine();
        
            for(int i = 0; i < n; i++){
                String line = sc.nextLine();
                String[] parts = line.split(" ");
                String type = parts[0];
                Field field;
            
                if (type.equals("property")) {
                    field = new Property();
                } else if (type.equals("service")) {
                    int amount = Integer.parseInt(parts[1]);
                    field = new Service(amount);
                } else if (type.equals("lucky")) {
                    int amount = Integer.parseInt(parts[1]);
                    field = new Lucky(amount);
                } else {
                    throw new IllegalArgumentException("Fields can only be of type Property, Service and Lucky");
                }
                board.addField(field);
            }
                    
            int numPlayers = sc.nextInt();
            sc.nextLine();
            
            for (int i = 0; i < numPlayers; i++) {
                String line = sc.nextLine().trim();
                String[] parts = line.split(" ");
                
                if (parts.length < 2) throw new IllegalArgumentException("Invalid file structure, every player needs to have name and strategy");
                
                String name = parts[0];
                String strategyType = parts[1];
                Player p;
                
                switch (strategyType) {
                    case "greedy":
                        p = new Greedy(name);
                        break;
                    case "careful":
                        p = new Careful(name);
                        break;
                    case "tactical":
                        p = new Tactical(name);
                        break;
                    default:
                        throw new IllegalArgumentException("Strategy can only be Greedy, Careful and Tactical");
                }
                players.add(p);
            }
                        
            while(sc.hasNextLine()){
                this.addDiceRoll(sc.nextInt());
            }
            
            if(diceRolls.size() <= 0) throw new IllegalArgumentException("Invalid file structure, dice rolls couldn't be read");
            
            int round = 1;
            while (players.size() > 1) {
                System.out.println("Round: " + round);
                List<Player> playersThisRound = new ArrayList<>(players);
                
                for (Player player : playersThisRound) {
                    if (!players.contains(player)) continue;
                    
                    System.out.println(player.getName() + "s turn:");
                    int roll = this.rollTheDice();
                    System.out.println("Rolled: " + roll);
            
                    player.move(roll, board.getSize());
                    Field field = board.getField(player.getCurrentPosition());
                    System.out.println("Landed on " + field.getFieldName());
            
                    field.onStep(player);
            
                    if (!player.isPlaying()) {
                        System.out.println(player.getName() + " is out.");
                        this.playerWentBankrupt(player);
                    } else {
                        System.out.println(player.getName() + " balance: " + player.getCurrentBalance());
                    }
                }
                round++;
                System.out.println();
                if (players.size() <= 1) break;
            }
            if (players.isEmpty()) {
                System.out.println("All players got eliminated!");
           } else {
                System.out.println("Winner is: " + players.get(0).getName() + ". He's current balance is: " + players.get(0).getCurrentBalance() + 
                                    ". Number of properties: " + players.get(0).propertySize() );
           }

        } 
        catch (FileNotFoundException e){
            System.err.println("Error reading file" + e.getMessage());
        }
    
    }
    
    
    /**
     * Returns the players.
     * 
     * @return the current players.
     */
    public List<Player> getPlayers() {
        return players;
    }
    
    /**
     * Returns the game board.
     * 
     * @return the current game board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Sets the game board.
     * 
     * @param board the board to set
     * @throws IllegalArgumentException if board is null or empty
     */
    public void setBoard(Board board) {
        if(board == null || board.getSize() == 0) throw new IllegalArgumentException("Board cannot be empty");
        this.board = board;
    }
    
    /**
     * Adds a player to the game.
     * 
     * @param p the player to add
     * @throws IllegalArgumentException if player is null
     */
    public void addPlayer(Player p){
        if(p == null) throw new IllegalArgumentException("Player cannot be null");
        this.players.add(p);
    }
    
    /**
     * Removes a bankrupt player from the game.
     * 
     * @param p the player who went bankrupt
     * @throws IllegalArgumentException if player is null
     */
    public void playerWentBankrupt(Player p){
        if(p == null) throw new IllegalArgumentException("Player cannot be null");
        p.goBankrupt();
        this.players.remove(p);
    }
    
    /**
     * Adds a dice roll to the sequence of dice rolls.
     * 
     * @param n the dice roll value (1-6)
     * @throws IllegalArgumentException if dice roll is not between 1 and 6
     */
    public void addDiceRoll(int n){
        if(n > 6 || n < 1) throw new IllegalArgumentException("Dice roll cannot be less then 1 or more then 6");
        this.diceRolls.add(n);
    }
    
    /**
     * Simulates rolling the dice by returning the next dice roll from the sequence.
     * Cycles through the dice rolls when the end is reached.
     * 
     * @return the next dice roll value
     */
    public int rollTheDice() {
        int n = diceRolls.get(nextDice);
        if(nextDice < (diceRolls.size()-1)) nextDice++;
        else nextDice = 0;
        return n;
    }
    
}
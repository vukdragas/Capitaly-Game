/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package capitaly;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author wolfd
 */
public class CapitalyTest {
    /**
     * Test of startGame method, of class Capitaly.
     */
    @Test
    public void testStartGame() {
        System.out.println("startGame");
        String fname = "input.txt";
        Capitaly instance = new Capitaly();
        instance.startGame(fname);
        assertEquals(1, instance.getPlayers().size());
    }

    /**
     * Test of getBoard method, of class Capitaly.
     */
    @Test
    public void testGetBoard() {
        System.out.println("getBoard");
        Capitaly instance = new Capitaly();
        Board b = new Board();
        Field p = new Property();
        b.addField(p);
        instance.setBoard(b);
        Board result = instance.getBoard();
        assertEquals(b, result);
    }

    /**
     * Test of setBoard method, of class Capitaly.
     */
    @Test
    public void testSetBoard() {
        System.out.println("setBoard");
        Board board = new Board();
        Field p = new Property();
        board.addField(p);
        Capitaly instance = new Capitaly();
        instance.setBoard(board);
        assertEquals(board, instance.getBoard());
    }

    /**
     * Test of addPlayer method, of class Capitaly.
     */
    @Test
    public void testAddPlayer() {
        System.out.println("addPlayer");
        Player p = new Greedy("John");
        Capitaly instance = new Capitaly();
        instance.addPlayer(p);
        assertEquals(1, instance.getPlayers().size());
    }

    /**
     * Test of playerWentBankrupt method, of class Capitaly.
     */
    @Test
    public void testPlayerWentBankrupt() {
        System.out.println("playerWentBankrupt");
        Player p = new Greedy("John");
        Capitaly instance = new Capitaly();
        instance.addPlayer(p);
        instance.playerWentBankrupt(p);
        assertEquals(0, instance.getPlayers().size());
    }

    /**
     * Test of addDiceRoll method, of class Capitaly.
     */
    @Test
    public void testAddDiceRoll() {
        System.out.println("addDiceRoll");
        int n = 3;
        Capitaly instance = new Capitaly();
        instance.addDiceRoll(n);
        assertEquals(n, instance.rollTheDice());
    }

    /**
     * Test of rollTheDice method, of class Capitaly.
     */
    @Test
    public void testRollTheDice() {
        System.out.println("rollTheDice");
        int n = 3;
        Capitaly instance = new Capitaly();
        instance.addDiceRoll(n);
        assertEquals(n, instance.rollTheDice());
    }
    
}

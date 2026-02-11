/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package capitaly;

import java.util.List;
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
public class PlayerTest {
    /**
     * Test of move method, of class Player.
     */
    @Test
    public void testMove() {
        System.out.println("move");
        int steps = 3;
        int boardSize = 6;
        Player instance = new Greedy("John");
        instance.move(steps, boardSize);
        assertEquals(3, instance.getCurrentPosition());
    }

    /**
     * Test of getName method, of class Player.
     */
    @Test
    public void testGetName() {
        System.out.println("getName");
        Player instance = new Greedy("John");
        String expResult = "John";
        String result = instance.getName();
        assertEquals(expResult, result);
    }

    /**
     * Test of isPlaying method, of class Player.
     */
    @Test
    public void testIsPlaying() {
        System.out.println("isPlaying");
        Player instance = new Greedy("John");
        boolean expResult = true;
        boolean result = instance.isPlaying();
        assertEquals(expResult, result);
    }

    /**
     * Test of getCurrentBalance method, of class Player.
     */
    @Test
    public void testGetCurrentBalance() {
        System.out.println("getCurrentBalance");
        Player instance = new Greedy("John");
        int expResult = 10000;
        int result = instance.getCurrentBalance();
        assertEquals(expResult, result);
    }

    /**
     * Test of getOwnedProperties method, of class Player.
     */
    @Test
    public void testGetOwnedProperties() {
        System.out.println("getOwnedProperties");
        Player instance = new Greedy("John");
        int expResult = 1;
        Property p = new Property();
        instance.buyProperty(p);
        int result = instance.propertySize();
        assertEquals(expResult, result);
    }

    /**
     * Test of propertySize method, of class Player.
     */
    @Test
    public void testPropertySize() {
        System.out.println("propertySize");
        Player instance = new Greedy("John");
        int expResult = 1;
        Property p = new Property();
        instance.buyProperty(p);
        int result = instance.propertySize();
        assertEquals(expResult, result);
    }

    /**
     * Test of buyProperty method, of class Player.
     */
    @Test
    public void testBuyProperty() {
        System.out.println("buyProperty");
        Player instance = new Greedy("John");
        int expResult = 1;
        Property p = new Property();
        instance.buyProperty(p);
        int result = instance.propertySize();
        assertEquals(expResult, result);
    }

    /**
     * Test of getCurrentPosition method, of class Player.
     */
    @Test
    public void testGetCurrentPosition() {
        System.out.println("getCurrentPosition");
        Player instance = new Greedy("John");
        int expResult = 0;
        int result = instance.getCurrentPosition();
        assertEquals(expResult, result);
    }

    /**
     * Test of receiveMoney method, of class Player.
     */
    @Test
    public void testReceiveMoney() {
        System.out.println("receiveMoney");
        int amount = 1000;
        Player instance = new Greedy("John");
        instance.receiveMoney(amount);
        assertEquals(11000, instance.getCurrentBalance());
    }

    /**
     * Test of deductMoney method, of class Player.
     */
    @Test
    public void testDeductMoney() {
        System.out.println("deductMoney");
        int amount = 1000;
        Player instance = new Greedy("john");
        instance.deductMoney(amount);
        assertEquals(9000, instance.getCurrentBalance());
    }

    /**
     * Test of payOwner method, of class Player.
     */
    @Test
    public void testPayOwner() {
        System.out.println("payOwner");
        Player o = new Greedy("john");
        int amount = 100;
        Player instance = new Greedy("not john");
        instance.payOwner(o, amount);
        assertEquals(9900, instance.getCurrentBalance());
    }

    /**
     * Test of goBankrupt method, of class Player.
     */
    @Test
    public void testGoBankrupt() {
        System.out.println("goBankrupt");
        Player instance = new Greedy("John");
        Property p = new Property();
        instance.buyProperty(p);
        instance.goBankrupt();
        assertEquals(0, instance.propertySize());
        
    }
}

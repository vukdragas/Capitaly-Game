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
public class TacticalTest {
    /**
     * Test of changeSkipValue method, of class Tactical.
     */
    @Test
    public void testChangeSkipValue() {
        System.out.println("changeSkipValue");
        Tactical instance = new Tactical("John");
        instance.changeSkipValue();
        assertEquals(true, instance.shouldPlayerBuy());
    }

    /**
     * Test of shouldPlayerBuy method, of class Tactical.
     */
    @Test
    public void testShouldPlayerBuy() {
        System.out.println("shouldPlayerBuy");
        Tactical instance = new Tactical("John");
        boolean expResult = false;
        boolean result = instance.shouldPlayerBuy();
        assertEquals(expResult, result);
    }

    /**
     * Test of considerPurchase method, of class Tactical.
     */
    @Test
    public void testConsiderPurchase() {
        System.out.println("considerPurchase");
        Property p = new Property();
        Tactical instance = new Tactical("John");
        instance.considerPurchase(p);
        assertEquals(0, instance.propertySize());
    }
    
}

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
public class GreedyTest {
    /**
     * Test of considerPurchase method, of class Greedy.
     */
    @Test
    public void testConsiderPurchase() {
        System.out.println("considerPurchase");
        Property p = new Property();
        Player instance = new Greedy("John");
        instance.considerPurchase(p);
        assertEquals(1, instance.propertySize());
    }
    
}

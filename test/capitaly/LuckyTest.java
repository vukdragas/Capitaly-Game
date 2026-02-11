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
public class LuckyTest {
    /**
     * Test of getAmount method, of class Lucky.
     */
    @Test
    public void testGetAmount() {
        System.out.println("getAmount");
        Lucky instance = new Lucky(100);
        assertEquals(100, instance.getAmount());
    }

    /**
     * Test of onStep method, of class Lucky.
     */
    @Test
    public void testOnStep() {
        System.out.println("onStep");
        Player player = new Greedy("John");
        Lucky instance = new Lucky(10);
        instance.onStep(player);
        assertEquals(10010, player.getCurrentBalance());
    }
    
}

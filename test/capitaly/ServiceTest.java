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
public class ServiceTest {

    /**
     * Test of getAmount method, of class Service.
     */
    @Test
    public void testGetAmount() {
        System.out.println("getAmount");
        Service instance = new Service(10);
        int expResult = 10;
        int result = instance.getAmount();
        assertEquals(expResult, result);
    }

    /**
     * Test of onStep method, of class Service.
     */
    @Test
    public void testOnStep() {
        System.out.println("onStep");
        Player player = new Greedy("john");
        Service instance = new Service(1000);
        instance.onStep(player);
        assertEquals(9000, player.getCurrentBalance());
    }
    
}

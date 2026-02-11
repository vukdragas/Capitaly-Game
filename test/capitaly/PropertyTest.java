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
public class PropertyTest {
    /**
     * Test of getOwner method, of class Property.
     */
    @Test
    public void testGetOwner() {
        System.out.println("getOwner");
        Property instance = new Property();
        Player expResult = new Greedy("John");
        expResult.buyProperty(instance);
        Player result = instance.getOwner();
        assertEquals(expResult, result);
    }

    /**
     * Test of setOwner method, of class Property.
     */
    @Test
    public void testSetOwner() {
        System.out.println("setOwner");
        Player o = new Greedy("john");
        Property instance = new Property();
        instance.setOwner(o);
        assertEquals(o, instance.getOwner());
        
    }

    /**
     * Test of isOwned method, of class Property.
     */
    @Test
    public void testIsOwned() {
        System.out.println("isOwned");
        Property instance = new Property();
        boolean expResult = false;
        boolean result = instance.isOwned();
        assertEquals(expResult, result);
    }

    /**
     * Test of isHouseBuilt method, of class Property.
     */
    @Test
    public void testIsHouseBuilt() {
        System.out.println("isHouseBuilt");
        Property instance = new Property();
        boolean expResult = false;
        boolean result = instance.isHouseBuilt();
        assertEquals(expResult, result);
    }

    /**
     * Test of buildHouse method, of class Property.
     */
    @Test
    public void testBuildHouse() {
        System.out.println("buildHouse");
        Player o = new Greedy("john");
        Property instance = new Property();
        instance.buildHouse(o);
        assertEquals(true, instance.isHouseBuilt());
    }

    /**
     * Test of resetOwnership method, of class Property.
     */
    @Test
    public void testResetOwnership() {
        System.out.println("resetOwnership");
        Property instance = new Property();
        Player o = new Greedy("John");
        o.buyProperty(instance);
        instance.buildHouse(o);
        instance.resetOwnership();
        assertEquals(false, instance.isHouseBuilt());
    }

    /**
     * Test of onStep method, of class Property.
     */
    @Test
    public void testOnStep() {
        System.out.println("onStep");
        Player player = new Greedy("john");
        Property instance = new Property();
        instance.onStep(player);
        assertEquals(1, player.propertySize());
    }
    
}

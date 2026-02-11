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
public class BoardTest {
    
    public BoardTest() {
    }
    /**
     * Test of addField method, of class Board.
     */
    @Test
    public void testAddField() {
        System.out.println("addField");
        Field f = new Property();
        Board instance = new Board();
        instance.addField(f);
        assertEquals(1, instance.getSize());
    }

    /**
     * Test of getField method, of class Board.
     */
    @Test
    public void testGetField() {
        System.out.println("getField");
        Field f = new Property();
        Board instance = new Board();
        instance.addField(f);
        Field expResult = instance.getField(0);
        assertEquals(f.getFieldName(), expResult.getFieldName());
    }

    /**
     * Test of getSize method, of class Board.
     */
    @Test
    public void testGetSize() {
        System.out.println("getSize");
        Board instance = new Board();
        int expResult = 0;
        int result = instance.getSize();
        assertEquals(expResult, result);
    }
    
}

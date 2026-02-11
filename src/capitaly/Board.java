/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a game board composed of fields.
 * The board maintains a collection of fields that players can move through.
 * 
 * @author wolfd
 */
public class Board {
    private List<Field> fields;

    /**
     * Constructs an empty game board.
     */
    public Board() {
        fields = new ArrayList<>();;
    }

    /**
     * Adds a field to the board.
     * 
     * @param f the field to be added to the board
     * @throws IllegalArgumentException if the field is null
     */
    public void addField(Field f) {
        if (f == null) throw new IllegalArgumentException("Field to be removed cannot be null");
        fields.add(f);
    }

    /**
     * Retrieves the field at the specified position on the board.
     * 
     * @param p the position of the field to retrieve
     * @return the field at the specified position
     * @throws IllegalArgumentException if the position is out of bounds
     */
    public Field getField(int p) {
        if(p < 0 || p >= fields.size()) throw new IllegalArgumentException("Position of field cannot be less the 0 or more then board length");
        return fields.get(p);
    }

    /**
     * Returns the number of fields on the board.
     * 
     * @return the total number of fields on the board
     */
    public int getSize() {
        return fields.size();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capitaly;

/**
 * Abstract base class representing a field on the game board.
 * Defines the common structure and behavior for all field types in the Capitaly game.
 * Each field type must implement its specific behavior when a player steps on it.
 * 
 * @author wolfd
 */
public abstract class Field {
    FieldType fieldType;
    
    /**
     * Constructs a field with the specified field type.
     * 
     * @param ft the type of this field
     */
    public Field(FieldType ft){
        this.fieldType = ft;
    }

    /**
     * Returns the type of this field.
     * 
     * @return the field type
     */
    public FieldType getFieldType() {
        return fieldType;
    }
    
    /**
     * Returns the name of this field as a string representation of its type.
     * 
     * @return the field name
     */
    public String getFieldName(){
        return fieldType.toString();
    }
    
    /**
     * Abstract method defining the action that occurs when a player steps on this field.
     * Must be implemented by concrete field subclasses.
     * 
     * @param player the player who stepped on the field
     */
    public abstract void onStep(Player player);
}
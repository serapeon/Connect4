/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package c4.forms;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 * Area is an abstract class and you cannot create an object from it
 * Has instance variables (x,y), width and color
 * Is a superclass for square and ring 
 * @author Instructor
 */

 
public abstract class Area {
    
    // Instance variables in the class Area
    /**
     * xPos is x value
     */
    protected int xPos = 50;
    /**
     * yPos is y value
     */
    protected int yPos = 50;
    /**
     * width is the width
     */
    protected final int width = 20;
    
    /**
     * The color - initialized as red
     */
    protected Color color = Color.RED;

    public Area() {
    }

    // Get and set methods in the class
    public void setX(int xPos) {
       this.xPos = xPos;
    }

    public int getX() {
        return xPos;
    }

    public void setY(int yPos) {
        this.yPos = yPos;
    }

    public int getY() {
        return yPos;
    }

    public int getWidth() {
        return width;
    }

    public void setColor(Color c) {
        this.color = c;
    }

    public Color getColor() {
        return color;
    }
    
    protected abstract void printPosition();

    /**
     * Moves the square to point (x,y) on JPanel p 
     * Redefinition of the method from the superclass Area
     * @param p the panel to draw on
     * @param x x value of the point (x,y) to move the square to
     * @param y y value of the point (x,y) to move the square to
     */
    
    public void moveObject(JPanel p, int x, int y) {
        int OFFSET = 1;
        if ((getX() != x) || (getY() != y)) {
            // Redraws the rectangle under the old area of the square
            p.repaint(getX(), getY(), getWidth() + OFFSET, getWidth() + OFFSET); // Here was getHeight in the square
            // Moves the square to (x,y)
            setX(x);
            setY(y);
            // Redraws the rectangle under the new area of the square
            p.repaint(getX(), getY(), getWidth() + OFFSET, getWidth() + OFFSET); // Here was getHeight in the square
        }
    }
    /**
     * Draws the area 
     * Must be overridden with @Override in subclasses, e.g. Square or Ring
     * @param g graphics object to draw on
     */
    public abstract void paint( Graphics g);
    
    /**
     * Checks if coordinates (x,y) are within the object
     * @return true if coordinates are within the area otherwise false 
     */
    public abstract boolean within (int x, int y);
        
}


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package c4.forms;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Square that can be drawn. Has height in addition to (x,y) and width which it
 * gets from Area 
 * @author Instructor
 * 
 * @version 1
 */
public class Square extends Area {

     /**
     * height is the height of the square;
     */
    private final int height;
    
    /**
     * Creates a square of color c
     * @param c color 
     */
    public Square(Color c) {
        color = c;
        height = 20;
    }
    
/**
 * Returns the height of the square 
 * @return height
 */
    public int getHeight(){
        return height;
    }
    
    @Override
    public void printPosition() {
        System.out.println ("x " + xPos + "y " + yPos + "width "+width+" height"+height);
    }
/**
     *  Draws a square that is defined at xPos, yPos 
     *  with width width and height height. Overrides method that was defined in Area (@Override)
     *  @param g Graphics object to draw on
     *
     */
   @Override 
    public void paint(Graphics g){
       // use the instance variable
        g.setColor(color);
        g.fillRect(xPos,yPos,width,height);
        g.setColor(Color.BLACK);
        g.drawRect(xPos,yPos,width,height); 
    }
    
    @Override
    public boolean within(int x, int y) {
       //return ( (y-yPos-1) <= height && (x-xPos-1) <= width); 
       return ( Math.abs(y-yPos-1) <= height && Math.abs(x-xPos-1) <= width );
    }
    
}




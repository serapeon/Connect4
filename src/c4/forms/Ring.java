/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package c4.forms;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;


/**
 * Ring that can be drawn
 * @author given from teacher
 * 
 * @version 1
 */
public class Ring extends Area {

    
    /**
     * Creates a Ring object of color c 
     * @param c color of the ring
     */
    public Ring(Color c) {
        color = c;
    }
    
    public Point middle () {
        Point p;
        p = new Point();
        p.x = xPos+width/2;
        p.y = yPos + width/2;
        return p;
    }
    
    @Override
    public void printPosition() {
        System.out.println ("x " + xPos + "y " + yPos + "width "+width);
    }
    
/**
     *  Draws a ring that is defined at xPos, yPos 
     *  with width width and height height
     *  Overrides method that was defined in Area
     *  @param g Graphics object to draw on
     *
     */
    @Override
    public void paint (Graphics g){
        g.setColor(color);
        g.fillOval(xPos, yPos, width, width);
        g.setColor(Color.BLACK);
        g.drawOval(xPos, yPos, width, width);  
    }
    
    @Override
    public boolean within(int x, int y) {
        Point p = middle();
        return (Math.pow(x-p.x,2) + Math.pow(y-p.y,2)) <= Math.pow(width,2); 
    }
}



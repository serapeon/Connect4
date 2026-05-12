/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package c4.ui;

import c4.forms.Square;
import c4.forms.Area;
import c4.forms.Ring;
import c4.process.Grid;
import c4.process.Grid.PieceType;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author serapeon
 */
public class FreePawnsPanel extends javax.swing.JPanel {

    private ArrayList<Area> areas;
    private Area currentPawn;
    int nrOfColumn;
    // to know how far to drop the piece, counters
    int linePanel0;
    int linePanel1;
    int linePanel2;
    int linePanel3;
    // so it's possible to put piece back to its original place
    int currentPawnXOld;
    int currentPawnYOld;
    
    // Timer to handle stuck pieces
    private javax.swing.Timer dragTimeoutTimer;
    
    Grid myGrid;
    
    PieceType typeOfPawn;
    PieceType previousPawnType;
    
    Point pHorizontal;
    Point pVertical;
    String pawnType;
    String temp;
    
    boolean gameOver;
    
    
    
    /**
     * Creates new form FreePawnsPanel
     */
    public FreePawnsPanel() {
        initComponents();
        
        areas = new ArrayList<>();
        myGrid = new Grid(new Point(4,8));
        previousPawnType = null;
        gameOver = false;
        // pieces set in array with specific coordinates so they are visible when drawn
        for (int i = 0; i < 10; i++) {
            Area f = new Square(Color.GREEN);
            f.setX(i*25+10);
            f.setY(10);
            areas.add(f);
        }
        for (int i = 0; i < 10; i++) {
            Area h = new Ring(Color.RED);
            h.setX(i*25+10);
            h.setY(40);
            areas.add(h);
        }
        
        linePanel0 = 0;
        linePanel1 = 0;
        linePanel2 = 0;
        linePanel3 = 0;
        
        // Initialize drag timeout timer (10 seconds - only for truly stuck pieces)
        dragTimeoutTimer = new javax.swing.Timer(10000, new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (currentPawn != null) {
                    restorePieceToOriginalPosition();
                }
            }
        });
        dragTimeoutTimer.setRepeats(false);
        
        addMouseMotionListener(new MouseAdapter() {        
            @Override public void mouseDragged(MouseEvent e) {                
                movePiece(e.getX(),e.getY(), currentPawn);   
            }        
        });
        
        // Mouse handler for pressed events         
        addMouseListener(new MouseAdapter() {        
            @Override public void mousePressed(MouseEvent e) {                
                currentPawn = getAreaAt(e.getX(),e.getY());  
                if (currentPawn != null) {
                    currentPawnXOld = currentPawn.getX();
                    currentPawnYOld = currentPawn.getY();
                    
                    // Start timeout timer when piece is picked up
                    dragTimeoutTimer.restart();
                }
            }        
        });
        
        addMouseListener(new MouseAdapter() {            
            @Override            
            public void mouseReleased(MouseEvent e) {
                handlePieceRelease(e.getX(), e.getY());
            }
        });
    }
    
    /**
     * Restores the current piece to its original position by reorganizing all pieces in proper grid layout
     */
    private void restorePieceToOriginalPosition() {
        if (currentPawn != null) {
            // Ensure the piece is in the areas list
            if (!areas.contains(currentPawn)) {
                areas.add(currentPawn);
            }
            
            // Reorganize ALL pieces to ensure proper grid layout
            reorganizeAllPieces();
            
            repaint();
            currentPawn = null; // Clear reference
            
            // Stop the timeout timer
            if (dragTimeoutTimer != null && dragTimeoutTimer.isRunning()) {
                dragTimeoutTimer.stop();
            }
        }
    }
    
    /**
     * Reorganizes all pieces in areas to the proper grid layout
     * Squares go in top row, rings in bottom row
     */
    private void reorganizeAllPieces() {
        int squareCount = 0;
        int ringCount = 0;
        
        // Count and position all squares first (top row)
        for (Area piece : areas) {
            if (piece instanceof Square) {
                piece.setX(squareCount * 25 + 10);
                piece.setY(10);
                squareCount++;
            }
        }
        
        // Count and position all rings (bottom row)  
        for (Area piece : areas) {
            if (piece instanceof Ring) {
                piece.setX(ringCount * 25 + 10);
                piece.setY(40);
                ringCount++;
            }
        }
    }
    
    /**
     * resets grid, empties areas list and fills it again with 20 pieces
     * sets other variables back to initial state
     */
    void startNewGame() {
        myGrid = new Grid(new Point(4,8));
        previousPawnType = null;
        areas.clear();
        
        gameOver = false;
        
        for (int i = 0; i < 10; i++) {
            Area f = new Square(Color.GREEN);
            f.setX(i*25+10);
            f.setY(10);
            areas.add(f);
        }
        for (int i = 0; i < 10; i++) {
            Area h = new Ring(Color.RED);
            h.setX(i*25+10);
            h.setY(40);
            areas.add(h);
        }
        
        linePanel0 = 0;
        linePanel1 = 0;
        linePanel2 = 0;
        linePanel3 = 0;
        
        ((T4) getTopLevelAncestor()).eraseMessage();
        
        repaint();
    }

    /**
     * Handles the release of a dragged piece
     */
    private void handlePieceRelease(int mouseX, int mouseY) {
        // Only proceed if we have a valid piece that was being dragged
        if (currentPawn == null) {
            return;
        }
        
        // Determine which column the piece was released over based on coordinates
        nrOfColumn = determineColumnFromCoordinates(mouseX, mouseY);
        
        // Get the corresponding ColumnPanel for animation
        ColumnPanel d = null;
        if (nrOfColumn >= 0 && nrOfColumn < 4) {
            T4 parentFrame = (T4) getTopLevelAncestor();
            d = (ColumnPanel) parentFrame.panels[nrOfColumn];
        }
        
        if (gameOver) {            showGameOverDialog();
        } else if (d == null || nrOfColumn < 0) {
            // Not dropped over a valid column - return piece to original position            restorePieceToOriginalPosition();
        } else {
            switch(nrOfColumn) {
                case 0:
                    if (myGrid.isFree(0)) {
                        typeOfPawn = myGrid.findPieceType(currentPawn.getClass().toString());
                        if ((previousPawnType == null) || (typeOfPawn != previousPawnType)) {
                            myGrid.placePieceIn(0, typeOfPawn);
                            
                            // Remove piece from the pieces pool BEFORE starting animation
                            // This prevents it from being painted during animation
                            areas.remove(currentPawn);                            // Start the animation - the piece is now owned by the ColumnPanel
                            d.putIn(currentPawn, linePanel0);
                            
                            if (isWinner(d)) {
                                gameOver = true;
                                showWinDialog();
                            }
                            
                            linePanel0++;
                            previousPawnType = typeOfPawn;
                            
                            if (dragTimeoutTimer != null && dragTimeoutTimer.isRunning()) {
                                dragTimeoutTimer.stop();
                            }
                            currentPawn = null;
                        } else {
                            restorePieceToOriginalPosition();
                        }
                    } else {
                        restorePieceToOriginalPosition();
                    }
                    break;
                case 1:
                    if (myGrid.isFree(1)) {
                        typeOfPawn = myGrid.findPieceType(currentPawn.getClass().toString());
                        if ((previousPawnType == null) || (typeOfPawn != previousPawnType)) {
                            myGrid.placePieceIn(1, typeOfPawn);
                            
                            // Remove piece from the pieces pool BEFORE starting animation
                            areas.remove(currentPawn);
                            
                            // Start the animation - the piece is now owned by the ColumnPanel
                            d.putIn(currentPawn, linePanel1);
                            
                            if (isWinner(d)) {
                                gameOver = true;
                                showWinDialog();
                            }
                            
                            linePanel1++;
                            previousPawnType = typeOfPawn;
                            
                            if (dragTimeoutTimer != null && dragTimeoutTimer.isRunning()) {
                                dragTimeoutTimer.stop();
                            }
                            currentPawn = null;
                        } else {
                            restorePieceToOriginalPosition();
                        }
                    } else {
                        restorePieceToOriginalPosition();
                    }
                    break;
                case 2:                    if (myGrid.isFree(2)) {                        typeOfPawn = myGrid.findPieceType(currentPawn.getClass().toString());
                        if ((previousPawnType == null) || (typeOfPawn != previousPawnType)) {
                            myGrid.placePieceIn(2, typeOfPawn);
                            
                            // Remove piece from the pieces pool BEFORE starting animation
                            areas.remove(currentPawn);                            // Start the animation - the piece is now owned by the ColumnPanel
                            d.putIn(currentPawn, linePanel2);
                            
                            if (isWinner(d)) {
                                gameOver = true;
                                showWinDialog();
                            }
                            
                            linePanel2++;
                            previousPawnType = typeOfPawn;
                            
                            if (dragTimeoutTimer != null && dragTimeoutTimer.isRunning()) {
                                dragTimeoutTimer.stop();
                            }
                            currentPawn = null;
                        } else {
                            restorePieceToOriginalPosition();
                        }
                    } else {
                        restorePieceToOriginalPosition();
                    }
                    break;
                case 3:                    if (myGrid.isFree(3)) {                        typeOfPawn = myGrid.findPieceType(currentPawn.getClass().toString());
                        if ((previousPawnType == null) || (typeOfPawn != previousPawnType)) {
                            myGrid.placePieceIn(3, typeOfPawn);
                            
                            // Remove piece from the pieces pool BEFORE starting animation
                            areas.remove(currentPawn);                            // Start the animation - the piece is now owned by the ColumnPanel
                            d.putIn(currentPawn, linePanel3);
                            
                            if (isWinner(d)) {
                                gameOver = true;
                                showWinDialog();
                            }
                            
                            linePanel3++;
                            previousPawnType = typeOfPawn;
                            
                            if (dragTimeoutTimer != null && dragTimeoutTimer.isRunning()) {
                                dragTimeoutTimer.stop();
                            }
                            currentPawn = null;
                        } else {
                            restorePieceToOriginalPosition();
                        }
                    } else {
                        restorePieceToOriginalPosition();
                    }
                    break;
            }
            
            if (areas.isEmpty()) showGameOverDialog();
        }
    }
    
    private void movePiece(int x, int y, Area f) {          
        if (f != null) {            
            f.moveObject(this, x, y);        
        } 
    } 
    
    private Area getAreaAt(int x, int y) {       
        for (Area f: areas) {           
            if(f.within(x,y)) {  
                return f;           
            } 
        }        
        return null;     
    }

    @Override       
    protected void paintComponent(Graphics g) {        
        super.paintComponent(g);
        for(Area f: areas) {                
            f.paint(g);
        }             
    }

    /**
     * Determines which column (0-3) the given coordinates are over
     */
    private int determineColumnFromCoordinates(int x, int y) {
        T4 parentFrame = (T4) getTopLevelAncestor();
        if (parentFrame == null) return -1;
        
        // Convert the coordinates to the parent frame's coordinate system
        Point localPoint = new Point(x, y);
        Point parentPoint = SwingUtilities.convertPoint(this, localPoint, parentFrame);
        
        // Check each column panel to see if the point is within its bounds
        for (int i = 0; i < 4; i++) {
            if (parentFrame.panels[i] != null) {
                JComponent panel = parentFrame.panels[i];
                Rectangle bounds = panel.getBounds();
                if (bounds.contains(parentPoint)) {
                    return i;
                }
            }
        }
        return -1; // Not over any column
    }
    
    /**
     * Checks if there's a winning condition after placing a piece
     */
    private boolean isWinner(ColumnPanel columnPanel) {
        if (myGrid == null) return false;
        
        // Check for four in a row horizontally and vertically
        Point horizontal = myGrid.findFourHorizontal();
        Point vertical = myGrid.findFourVertical();
        
        return (horizontal != null) || (vertical != null);
    }
    
    /**
     * Shows the winning dialog
     */
    private void showWinDialog() {
        Point horizontal = myGrid.findFourHorizontal();
        Point vertical = myGrid.findFourVertical();
        
        String message = "Congratulations! You got four in a row";
        if (horizontal != null) {
            message += " horizontally at position (" + horizontal.x + ", " + horizontal.y + ")";
        } else if (vertical != null) {
            message += " vertically at position (" + vertical.x + ", " + vertical.y + ")";
        }
        message += "!";
        
        JOptionPane.showMessageDialog(this, message, "Winner!", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Shows the game over dialog (when all pieces are used)
     */
    private void showGameOverDialog() {
        JOptionPane.showMessageDialog(this, "Game Over - No more pieces!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
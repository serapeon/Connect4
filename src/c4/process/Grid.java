package c4.process;

import java.awt.Point;

/**
 * Grid.java
 *
 * The logic for the Connect Four game. The class has a two-dimensional array with width
 * columns and height rows. It also keeps track of the top free slot in each
 * column. The class keeps track of who is next to play. An enum (PieceType)
 * is used to represent different pieces, i.e. ring, square and empty. The class uses
 * the Point class to store (x,y) coordinates in the array.
 *
 * Note that the zero row in the array should appear as the bottom row in the grid
 * and the zero column should appear as the leftmost column in the
 * grid.
 *
 * Look especially at public methods
 *
 * Look at how you can use the findPieceType method
 *
 * @author Instructor
 *
 * @version 1
 * @date Feb 21, 2017
 */
public class Grid {

    private final int height; // height of the grid
    private final int width;   // width of the grid
    protected final PieceType[][] pieces; // the grid 
    protected final int[] topSlot;  // top free slot in the grid

    protected PieceType whoIsNext = PieceType.EMPTY;

    /**
     *
     * Below are private methods that you don't need to familiarize yourself
     * with specifically
     *
     */
    /**
     * Find four in a row in a one-dimensional array of size top
     *
     * @param g array to examine
     * @param top size of array
     * @return If four in a row are found then the position is returned otherwise -1
     */
    private int findFour(PieceType[] g, int top) {
        int r = 1;
        PieceType last;
        last = g[0];
        for (int j = 1; j < top; j++) {
            if (g[j] == PieceType.EMPTY) {
                return -1;
            }
            if (g[j] == last) {
                r++;
                if (r == 4) {
                    return j - 4 + 1;
                }
            } else {
                r = 1;
                last = g[j];
            }
        }
        return -1;
    }

    /**
     * Returns a row from a two-dimensional array
     *
     * @param pieces two-dimensional array
     * @param rowNumber the row to get
     * @param width width of the array
     * @return
     */
    private PieceType[] getRow(PieceType[][] pieces, int rowNumber, int width) {
        PieceType[] p = new PieceType[width];
        for (int i = 0; i < width; i++) {
            p[i] = pieces[i][rowNumber];
        }
        return p;
    }

    /**
     * *
     *
     * Here are public methods that you should familiarize yourself with and use in
     * your classes
     *
     */
    /**
     * setters and getters
     *
     */
    public PieceType getWhoIsNext() {
        return whoIsNext;
    }

    public void setWhoIsNext(PieceType whoIsNext) {
        this.whoIsNext = whoIsNext;
    }

    public enum PieceType {
        EMPTY, RING, SQUARE
    }

    /**
     * Constructor that takes in height and width of Connect 4 board, initializes two-dimensional
     * array of size width x height
     *
     * @param Point p - Point has x and y values. x and y are width and height and are
     * positive numbers greater than 0
     */
    public Grid(Point p) {
        width = (int) p.getX();
        height = (int) p.getY();
        pieces = new PieceType[width][height];
        topSlot = new int[width];

        // initialize pieces 
        for (int u = 0; u < width; u++) {
            java.util.Arrays.fill(pieces[u], PieceType.EMPTY);
            topSlot[u] = 0;
        }
    }

    /**
     * Places a piece of type t in the top slot in the grid. The method assumes that
     * there is a free slot and that i and j are legal
     *
     * @param i is the column in the grid
     * @param t is RING or SQUARE
     *
     */
    public void placePieceIn(int i, PieceType t) {
        pieces[i][topSlot[i]] = t;
        topSlot[i] = topSlot[i] + 1;
    }

    /**
     * Returns true if there is a free slot in the i-th column
     *
     * @param i the column
     * @return returns true if there is a free slot otherwise false
     */
    public boolean isFree(int i) {
        return topSlot[i] < height;
    }

    /**
     * Returns the number of the top slot in the i-th column in pieces
     *
     * @param i - column number
     * @return index of the top slot
     */
    public int getTopSlot(int i) {
        return topSlot[i];
    }

    /**
     * Find four pieces in a row vertically
     *
     * @return returns coordinates (from Point class) where the starting piece is or null
     * if nothing is found
     */
    public Point findFourVertical() {
        int p;

        for (int i = 0; i < width; i++) {
            p = findFour(pieces[i], topSlot[i]);
            for (int j = 0; j < topSlot[i]; j++) {
                if (p >= 0) {
                    return new Point(i, p);
                }
            }
        }
        return null;
    }

    /**
     * Find four pieces in a row horizontally
     *
     * @return returns coordinates (from Point class) where the starting piece is or null
     * if nothing is found
     */
    public Point findFourHorizontal() {
        int p;
        PieceType[] rowInGrid;
        for (int i = 0; i < height; i++) {
            rowInGrid = getRow(pieces, i, width);
            p = findFour(rowInGrid, width);
            if (p >= 0) {
                return new Point(p, i);
            }
        }
        return null;
    }

    /**
     * Returns PieceType of piece that has the name s
     *
     * NOTE that an example of usage from e.g. FreePawnsPanel could be:
     *
     * // first come the instance variables in FreePawnsPanel private final Grid
     * myGrid; private final ArrayList<Area> areas = new ArrayList<>();
     *
     * // Here comes an example of how the method is used
     * myGrid.findPieceType(areas.get(current).getClass().toString()));
     *
     *
     * @param s
     * @return
     */
    public PieceType findPieceType(String s) {
        switch (s) {
            case "class c4.forms.Square":
                return PieceType.SQUARE;
            case "class c4.forms.Ring":
                return PieceType.RING;
            default:
                return PieceType.EMPTY;
        }
    }
}

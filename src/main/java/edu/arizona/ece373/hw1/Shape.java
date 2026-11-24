//------------------------------------------------------
// Homework 1
// Written by: Victor Majore 23962903
// ECE 373 Object-Oriented Software Design, Section 001 - Fall 2026
// The University of Arizona
//------------------------------------------------------
package edu.arizona.ece373.hw1;

/**
 * A named pattern of live and dead cells that can be stamped onto a {@link GameOfLife} field.
 *
 * <p>Task 3 of the homework. A shape <em>is a</em> {@link Matrix} whose cells are only 0 or 1,
 * plus a name such as {@code "Beehive"}.</p>
 */
public class Shape extends Matrix {

    /** the name of the shape like beehive or boat */
    private String name;

    /**
     * Creates a named shape from a pattern of zeroes and ones.
     *
     * @param name the name of the shape, must not be {@code null} or blank
     * @param data the pattern, must be a legal matrix body containing only 0 and 1
     * @throws IllegalArgumentException if the name is missing, if {@code data} is not a legal
     *                                  matrix, or if any cell is not 0 or 1
     */
    public Shape(String name, int[][] data) {
        super(data);
        // super already checked that the array itself is ok, here we only check the 0 and 1 part
        for (int r = 0; r < getRows(); r++) {
            for (int c = 0; c < getColumns(); c++) {
                if (get(r, c) != 0 && get(r, c) != 1) {
                    throw new IllegalArgumentException("a shape can only have 0 and 1 in it");
                }
            }
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("the shape needs a name");
        }
        this.name = name;
    }

    /**
     * Returns the name of this shape.
     *
     * @return the shape name
     */
    public String getName() {
        return name;
    }

    /**
     * Renames this shape.
     *
     * @param name the new name, must not be {@code null} or blank
     * @throws IllegalArgumentException if the name is {@code null} or blank
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("the shape needs a name");
        }
        this.name = name;
    }

    /**
     * Returns the classic still-life "beehive", a 3x4 pattern that never changes.
     *
     * @return a new beehive shape
     */
    public static Shape beehive() {
        int[][] cells = {
            {0, 1, 1, 0},
            {1, 0, 0, 1},
            {0, 1, 1, 0}
        };
        return new Shape("Beehive", cells);
    }

    /**
     * Returns the classic still-life "boat", a 3x3 pattern that never changes.
     *
     * @return a new boat shape
     */
    public static Shape boat() {
        int[][] cells = {
            {1, 1, 0},
            {1, 0, 1},
            {0, 1, 0}
        };
        return new Shape("Boat", cells);
    }

    /**
     * Returns the horizontal phase of the oscillator "blinker", a 1x3 row of live cells.
     *
     * @return a new blinker shape
     */
    public static Shape blinker() {
        // just one row, it flips to the vertical version after one step
        int[][] cells = {{1, 1, 1}};
        return new Shape("Blinker", cells);
    }

    /**
     * Returns the classic spaceship "glider", a 3x3 pattern that travels one cell down and one
     * cell to the right every four generations.
     *
     * @return a new glider shape
     */
    public static Shape glider() {
        int[][] cells = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 1, 1}
        };
        return new Shape("Glider", cells);
    }

    /**
     * Returns the still-life "block", a 2x2 square of live cells.
     *
     * @return a new block shape
     */
    public static Shape block() {
        int[][] cells = {
            {1, 1},
            {1, 1}
        };
        return new Shape("Block", cells);
    }

    /**
     * Returns one phase of the period-two oscillator "toad", a 2x4 pattern.
     *
     * @return a new toad shape
     */
    public static Shape toad() {
        int[][] cells = {
            {0, 1, 1, 1},
            {1, 1, 1, 0}
        };
        return new Shape("Toad", cells);
    }

    /**
     * Showcase for Task 3: builds a beehive and a boat and prints both with a
     * {@link BoolMatrixPrinter}.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        System.out.println("hey! welcome to the shape showcase :)");
        System.out.println("here are two still lifes from the game of life, they never change at all");
        System.out.println("(1 means the cell is alive and 0 means its dead)");
        System.out.println();

        Shape beehive = Shape.beehive();
        Shape boat = Shape.boat();

        // using the interface type here so it works with any printer, not just the bool one
        MatrixPrinter printer = new BoolMatrixPrinter();

        System.out.println("this one is the " + beehive.getName() + " (" + beehive.getRows() + " x " + beehive.getColumns() + "):");
        System.out.println(printer.print(beehive));

        System.out.println("and this one is the " + boat.getName() + " (" + boat.getRows() + " x " + boat.getColumns() + "):");
        System.out.println(printer.print(boat));

        System.out.println("thats all the shapes for now, see ya!");
    }
}

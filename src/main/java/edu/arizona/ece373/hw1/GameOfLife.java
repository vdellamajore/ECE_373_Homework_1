//------------------------------------------------------
// Homework 1
// Written by: Victor Majore 23962903
// ECE 373 Object-Oriented Software Design, Section 001 - Fall 2026
// The University of Arizona
//------------------------------------------------------
package edu.arizona.ece373.hw1;

import java.util.Scanner;

/**
 * A Conway's Game of Life field.
 *
 * <p>Task 4 of the homework. The field <em>is a</em> {@link Matrix} in which {@code 1} means the
 * cell is alive and {@code 0} means it is dead. Cells outside the field always count as dead, so
 * the field does not wrap around at the edges.</p>
 *
 * <p>The rules for one generation are:</p>
 * <ul>
 *   <li>a live cell with fewer than two live neighbours dies;</li>
 *   <li>a live cell with two or three live neighbours survives;</li>
 *   <li>a live cell with more than three live neighbours dies;</li>
 *   <li>a dead cell with exactly three live neighbours becomes alive.</li>
 * </ul>
 */
public class GameOfLife extends Matrix {

    /** Value of a cell that is alive. */
    public static final int ALIVE = 1;

    /** Value of a cell that is dead. */
    public static final int DEAD = 0;

    /**
     * Creates an empty game field of the given size; every cell starts dead.
     *
     * @param rows    the height of the field, must be at least 1
     * @param columns the width of the field, must be at least 1
     * @throws IllegalArgumentException if {@code rows} or {@code columns} is less than 1
     */
    public GameOfLife(int rows, int columns) {
        super(rows, columns);
    }

    /**
     * Stamps a shape onto the field with its top-left cell at the given coordinate.
     *
     * @param shape  the shape to place, must not be {@code null}
     * @param row    the field row that receives row 0 of the shape
     * @param column the field column that receives column 0 of the shape
     * @throws IllegalArgumentException if {@code shape} is {@code null}, if the coordinate is
     *                                  negative, or if the shape does not fit entirely on the field
     */
    public void addShape(Shape shape, int row, int column) {
        if (shape == null) {
            throw new IllegalArgumentException("shape cant be null");
        }
        if (row < 0 || column < 0) {
            throw new IllegalArgumentException("row and column cant be negative");
        }
        // the last row/column of the shape still has to be inside the field
        if (row + shape.getRows() > getRows() || column + shape.getColumns() > getColumns()) {
            throw new IllegalArgumentException("the " + shape.getName() + " doesnt fit on the field at (" + row + ", " + column + ")");
        }

        // copy the shape cell by cell, (r, c) in the shape goes to (row + r, column + c) on the field
        for (int r = 0; r < shape.getRows(); r++) {
            for (int c = 0; c < shape.getColumns(); c++) {
                set(row + r, column + c, shape.get(r, c));
            }
        }
    }

    /**
     * Advances the field by one generation.
     *
     * <p>Compute the whole next generation into a local two-dimensional array first, and only
     * then install it with the inherited {@link Matrix#setData(int[][])}.</p>
     */
    public void step() {
        // we need a seperate array for the next generation, if we changed the field
        // while going through it the cells after would count the wrong neighbours
        int[][] next = new int[getRows()][getColumns()];

        for (int r = 0; r < getRows(); r++) {
            for (int c = 0; c < getColumns(); c++) {
                int aliveNeighbours = countLiveNeighbours(r, c);
                if (get(r, c) == ALIVE) {
                    // live cell survives only with 2 or 3 neighbours, otherwise it dies
                    // from being lonely or from overcrowding
                    if (aliveNeighbours == 2 || aliveNeighbours == 3) {
                        next[r][c] = ALIVE;
                    } else {
                        next[r][c] = DEAD;
                    }
                } else {
                    // dead cell comes back to life with exactly 3
                    if (aliveNeighbours == 3) {
                        next[r][c] = ALIVE;
                    } else {
                        next[r][c] = DEAD;
                    }
                }
            }
        }

        // now the whole generation is done so we can swap it in
        setData(next);
    }

    /**
     * Counts how many of the eight cells around a coordinate are alive.
     *
     * @param row    the row of the cell whose neighbours are counted
     * @param column the column of the cell whose neighbours are counted
     * @return a number between 0 and 8
     */
    public int countLiveNeighbours(int row, int column) {
        int count = 0;
        // go over the 3x3 box around the cell
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                // skip the cell itself, its not its own neighbour
                if (r == row && c == column) {
                    continue;
                }
                // the field doesnt wrap around so anything outside just counts as dead
                if (r < 0 || r >= getRows() || c < 0 || c >= getColumns()) {
                    continue;
                }
                if (get(r, c) == ALIVE) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Showcase for Task 4: builds a field holding a blinker and a glider and steps it a fixed
     * number of generations.
     *
     * @param args optional; args[0] is the number of generations to run, default 20
     * @throws InterruptedException if the animation is interrupted while sleeping between frames
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("hey! welcome to conway's game of life :)");
        System.out.println("1 is a live cell and 0 is a dead one, each picture is one generation");
        System.out.println();

        int generations = 20;
        if (args.length > 0) {
            // if someone passes a number when running it we use that one
            try {
                generations = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("\"" + args[0] + "\" is not a number so ill just do 20 generations");
            }
        } else {
            // no args so ask the user, pressing enter just keeps 20
            System.out.print("how many generations do you wanna see? (just press enter for 20): ");
            Scanner scanner = new Scanner(System.in);
            if (scanner.hasNextLine()) {
                String answer = scanner.nextLine().trim();
                if (!answer.isEmpty()) {
                    try {
                        generations = Integer.parseInt(answer);
                    } catch (NumberFormatException e) {
                        System.out.println("hmm thats not a number, ill just do 20 then");
                    }
                }
            }
            System.out.println();
        }
        // 0 or negative would mean nothing happens, so go back to 20
        if (generations < 1) {
            System.out.println("that number is too small, ill just do 20 then");
            generations = 20;
        }

        // big enough so the glider has room to fly for a while before it hits the wall
        GameOfLife game = new GameOfLife(20, 25);
        game.addShape(Shape.glider(), 1, 1);
        game.addShape(Shape.blinker(), 2, 15);
        // some extra shapes i added just for fun, they are far away so they dont mess each other up
        game.addShape(Shape.toad(), 10, 16);
        game.addShape(Shape.beehive(), 14, 3);
        game.addShape(Shape.block(), 15, 20);

        System.out.println("on the field: a Glider, a Blinker, a Toad, a Beehive and a Block");
        System.out.println();

        MatrixPrinter printer = new BoolMatrixPrinter();

        // show where everything starts before anything moves
        System.out.println("starting field:");
        System.out.println(printer.print(game));

        int generation = 1;
        while (generation <= generations) {
            // the handout says call step first and then print, i had it the other way before
            // so the last generation never got printed
            game.step();
            String picture = printer.print(game);
            System.out.println("generation " + generation + " of " + generations + ":");
            System.out.println(picture);
            generation++;
            // small pause so it looks like an animation instead of everything at once
            Thread.sleep(200);
        }

        System.out.println("thats it, all " + generations + " generations are done, thanks for watching! bye");
    }
}

//------------------------------------------------------
// Homework 1
// Written by: Victor Majore 23962903
// ECE 373 Object-Oriented Software Design, Section 001 - Fall 2026
// The University of Arizona
//------------------------------------------------------
package edu.arizona.ece373.hw1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link GameOfLife} (Task 4).
 *
 * <p>The handout asks for a game initialized with a Blinker and a Glider that is checked after
 * one step and after ten steps. Those two tests are supplied and are used for grading, so your
 * printer must produce exactly the strings below. The {@code @Disabled} methods are yours.</p>
 */
class GameOfLifeTest {

    /** The printer used to compare whole generations as strings. */
    private final MatrixPrinter printer = new BoolMatrixPrinter();

    /** A 12x12 field holding a horizontal blinker at (1,1) and a glider at (5,5). */
    private GameOfLife game;

    /** Builds the standard blinker-and-glider game before every test. */
    @BeforeEach
    void setUp() {
        game = new GameOfLife(12, 12);
        game.addShape(Shape.blinker(), 1, 1);
        game.addShape(Shape.glider(), 5, 5);
    }

    @Test
    @DisplayName("after one step the game field changed as expected")
    void fieldAfterOneStep() {
        game.step();
        String expected = ""
                + "+------------+\n"
                + "|001000000000|\n"
                + "|001000000000|\n"
                + "|001000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000001010000|\n"
                + "|000000110000|\n"
                + "|000000100000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "+------------+\n";
        assertEquals(expected, printer.print(game));
    }

    @Test
    @DisplayName("after ten steps the game field changed as expected")
    void fieldAfterTenSteps() {
        for (int i = 0; i < 10; i++) {
            game.step();
        }
        String expected = ""
                + "+------------+\n"
                + "|000000000000|\n"
                + "|011100000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000000|\n"
                + "|000000000100|\n"
                + "|000000010100|\n"
                + "|000000001100|\n"
                + "|000000000000|\n"
                + "+------------+\n";
        assertEquals(expected, printer.print(game));
    }

    @Test
    @DisplayName("addShape rejects a shape that does not fit on the field")
    void addShapeRejectsShapesThatDoNotFit() {
        GameOfLife small = new GameOfLife(5, 5);
        assertThrows(IllegalArgumentException.class, () -> small.addShape(Shape.glider(), 3, 0));
        assertThrows(IllegalArgumentException.class, () -> small.addShape(Shape.glider(), 0, 3));
        assertThrows(IllegalArgumentException.class, () -> small.addShape(Shape.glider(), -1, 0));
    }

    @Test
    @DisplayName("a still life does not change")
    void stillLifeDoesNotChange() {
        // 7x8 field so the beehive has empty space all around it
        GameOfLife still = new GameOfLife(7, 8);
        still.addShape(Shape.beehive(), 2, 2);
        String before = printer.print(still);
        for (int i = 0; i < 5; i++) {
            still.step();
        }
        assertEquals(before, printer.print(still));
    }

    @Test
    @DisplayName("a lone live cell dies of underpopulation")
    void loneCellDies() {
        GameOfLife lonely = new GameOfLife(3, 3);
        lonely.set(1, 1, GameOfLife.ALIVE);
        lonely.step();
        // new matrix is all zeros so it should print the same as the empty field
        assertEquals(printer.print(new Matrix(3, 3)), printer.print(lonely));
    }
}

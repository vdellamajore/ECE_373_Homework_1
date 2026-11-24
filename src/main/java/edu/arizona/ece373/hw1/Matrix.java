//------------------------------------------------------
// Homework 1
// Written by: Victor Majore 23962903
// ECE 373 Object-Oriented Software Design, Section 001 - Fall 2026
// The University of Arizona
//------------------------------------------------------
package edu.arizona.ece373.hw1;

/**
 * A rectangular, mutable matrix of {@code int} values.
 *
 * <p>Task 1 of the homework. The array of cells must stay {@code private}: everything outside
 * this class reaches the cells through the methods below.</p>
 */
public class Matrix {

    /** the actual numbers of the matrix, first index is the row and second is the column */
    private int[][] data;

    /**
     * Creates a matrix of the given size whose cells are all zero.
     *
     * @param rows    the number of rows, must be at least 1
     * @param columns the number of columns, must be at least 1
     * @throws IllegalArgumentException if {@code rows} or {@code columns} is less than 1
     */
    public Matrix(int rows, int columns) {
        // a matrix with 0 rows or 0 columns doesnt really make sense so we stop it here
        if (rows < 1 || columns < 1) {
            throw new IllegalArgumentException("matrix needs at least 1 row and 1 column");
        }

        // java fills a new int array with zeros already so we dont have to do it ourself
        data = new int[rows][columns];
    }

    /**
     * Creates a matrix that holds the given two-dimensional array of cells.
     *
     * @param data the cells, must be non-null, rectangular and at least 1x1
     * @throws IllegalArgumentException if {@code data} is {@code null}, has no rows, has no
     *                                  columns, has a {@code null} row, or is jagged
     */
    public Matrix(int[][] data) {
        // same checks as setData so i just reuse it instead of writing it twice
        checkData(data);
        this.data = data;
    }

    /**
     * Returns the cells of this matrix.
     *
     * @return the current values, {@code result[row][column]}
     */
    public int[][] getData() {
        // give back a copy, if we returned the real array someone could change
        // our matrix from outside and that breaks the whole private thing
        int[][] copy = new int[getRows()][getColumns()];
        for (int r = 0; r < getRows(); r++) {
            for (int c = 0; c < getColumns(); c++) {
                copy[r][c] = data[r][c];
            }
        }
        return copy;
    }

    /**
     * Replaces all cells of this matrix.
     *
     * <p>{@code GameOfLife.step()} uses this method to install the next generation.</p>
     *
     * @param data the new cells, must be non-null, rectangular and at least 1x1
     * @throws IllegalArgumentException if {@code data} is not a legal matrix body
     */
    public void setData(int[][] data) {
        checkData(data);
        this.data = data;
    }

    /**
     * Returns the number of rows of this matrix, i.e. the first dimension of the array.
     *
     * @return the row count, always at least 1
     */
    public int getRows() {
        return data.length;
    }

    /**
     * Returns the number of columns of this matrix, i.e. the second dimension of the array.
     *
     * @return the column count, always at least 1
     */
    public int getColumns() {
        // all rows are the same length (we check that) so row 0 is good enough
        return data[0].length;
    }

    /**
     * Returns the value of a single cell.
     *
     * @param row    the row index, {@code 0 <= row < getRows()}
     * @param column the column index, {@code 0 <= column < getColumns()}
     * @return the value stored in that cell
     * @throws IndexOutOfBoundsException if the coordinate is outside the matrix
     */
    public int get(int row, int column) {
        checkIndex(row, column);
        return data[row][column];
    }

    /**
     * Stores a value in a single cell.
     *
     * @param row    the row index, {@code 0 <= row < getRows()}
     * @param column the column index, {@code 0 <= column < getColumns()}
     * @param value  the value to store
     * @throws IndexOutOfBoundsException if the coordinate is outside the matrix
     */
    public void set(int row, int column, int value) {
        checkIndex(row, column);
        data[row][column] = value;
    }

    /**
     * checks if a 2d array is ok to be used as the matrix data
     *
     * @param array the array to check
     * @throws IllegalArgumentException if its null, empty, has a null row or the rows are diferent lengths
     */
    private void checkData(int[][] array) {
        if (array == null) {
            throw new IllegalArgumentException("the array cant be null");
        }
        if (array.length < 1) {
            throw new IllegalArgumentException("matrix needs at least 1 row");
        }
        if (array[0] == null || array[0].length < 1) {
            throw new IllegalArgumentException("matrix needs at least 1 column");
        }
        // every row has to be as long as the first one or else getColumns would lie
        for (int r = 0; r < array.length; r++) {
            if (array[r] == null || array[r].length != array[0].length) {
                throw new IllegalArgumentException("all the rows need to be the same length");
            }
        }
    }

    /**
     * makes sure a row and column are actually inside the matrix
     *
     * @param row    the row to check
     * @param column the column to check
     * @throws IndexOutOfBoundsException if the spot is outside the matrix
     */
    private void checkIndex(int row, int column) {
        if (row < 0 || row >= getRows() || column < 0 || column >= getColumns()) {
            throw new IndexOutOfBoundsException("(" + row + ", " + column + ") is outside the matrix");
        }
    }
}

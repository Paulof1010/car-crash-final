package io.codeforall.bootcamp.field;

public class Position {
    private final int col;
    private final int row;

    // Determine that the position of an object needs a value of col & row
    public Position(int col, int row) {
        this.col = col;
        this.row = row;
    }

    //Getters
    public int getCol() {
        return col;
    }
    public int getRow() {
        return row;
    }
}

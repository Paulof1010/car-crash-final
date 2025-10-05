package io.codeforall.bootcamp.cars;

import com.googlecode.lanterna.terminal.Terminal;
import io.codeforall.bootcamp.field.Field;
import io.codeforall.bootcamp.field.Position;


public class Bicycle extends Vehicle {

    private boolean movingRight = true;  // true = east, false = west
    private boolean movingDown = false;  // true = south, false = north
    private final boolean horizontal;    // true = horizontal movement

    public Bicycle(int col, int row) {
        super(new Position(col, row), 2, Terminal.Color.BLUE);

        // Determine initial movement direction
        // 50% chance to start horizontal or vertical
        horizontal = Math.random() < 0.5;
        movingDown = Math.random() < 0.5;
        movingRight = Math.random() < 0.5;
    }

    @Override
    public String toString() {
        return "B";
    }

    //Defining moving pattern for Wagon
    public void switchPosition() {

        // If horizontal is true, move horizontally, else move vertically
        if (horizontal) {
            // Move horizontally across the field
            if (movingRight) {
                moveEast();
                if (getPos().getCol() >= Field.getWidth() - 1) {
                    movingRight = false;  // reached right edge → turn around
                }
            } else {
                moveWest();
                if (getPos().getCol() <= 0) {
                    movingRight = true;   // reached left edge → turn around
                }
            }
        } else {
            // Move vertically across the field
            if (movingDown) {
                moveSouth();
                if (getPos().getRow() >= Field.getHeight() - 1) {
                    movingDown = false;   // reached bottom, then turn up
                }
            } else {
                moveNorth();
                if (getPos().getRow() <= 0) {
                    movingDown = true;    // reached top, then turn down
                }
            }
        }
    }
}

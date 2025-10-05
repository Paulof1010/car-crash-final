package io.codeforall.bootcamp.cars;

import com.googlecode.lanterna.terminal.Terminal;
import io.codeforall.bootcamp.field.Field;
import io.codeforall.bootcamp.field.Position;

public class Jesko extends Vehicle {

    private boolean movingRight = true;  // true = east, false = west
    private boolean movingDown = false;  // true = south, false = north
    private boolean horizontal;          // true = horizontal movement

    public Jesko(int col, int row) {
        super(new Position(col, row), 0, Terminal.Color.YELLOW);

        // Determine initial movement direction based on starting position
        horizontal = Math.random() < 0.5; // 50% chance to start horizontal or vertical
        movingRight = Math.random() < 0.5;
        movingDown = Math.random() < 0.5;
    }

    @Override
    public String toString() {
        return "J";
    }

    public void switchPosition() {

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
                    movingDown = false;   // reached bottom → turn up
                }
            } else {
                moveNorth();
                if (getPos().getRow() <= 0) {
                    movingDown = true;    // reached top → turn down
                }
            }
        }
    }
}

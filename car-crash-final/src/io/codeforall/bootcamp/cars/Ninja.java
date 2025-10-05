package io.codeforall.bootcamp.cars;

import com.googlecode.lanterna.terminal.Terminal;
import io.codeforall.bootcamp.field.Field;
import io.codeforall.bootcamp.field.Position;

public class Ninja extends Vehicle {

    private boolean movingRight = true;
    private boolean movingDown = true;

    public Ninja(int col, int row) {
        super(new Position(col, row), 1, Terminal.Color.GREEN);
    }

    @Override
    public String toString() {
        return "N";
    }

    public void switchPosition() {
        // Move diagonally
        if (movingRight && getPos().getCol() < Field.getWidth() - 1) moveEast();
        else if (!movingRight && getPos().getCol() > 0) moveWest();

        if (movingDown && getPos().getRow() < Field.getHeight() - 1) moveSouth();
        else if (!movingDown && getPos().getRow() > 0) moveNorth();

        // Bounce horizontally
        if (getPos().getCol() <= 0) movingRight = true;
        if (getPos().getCol() >= Field.getWidth() - 1) movingRight = false;

        // Bounce vertically
        if (getPos().getRow() <= 0) movingDown = true;
        if (getPos().getRow() >= Field.getHeight() - 1) movingDown = false;
    }



}

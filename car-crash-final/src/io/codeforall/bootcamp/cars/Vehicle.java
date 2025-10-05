package io.codeforall.bootcamp.cars;

import com.googlecode.lanterna.terminal.Terminal;
import io.codeforall.bootcamp.field.Field;
import io.codeforall.bootcamp.field.Position;

public abstract class Vehicle {

    //ATTRIBUTES
    private Position pos;
    private final int speed;
    private final Terminal.Color color;
    // Frame counter to manage movement timing
    private int frameCounter = 0;
    // Check if crashed
    private boolean crashed = false;

    //CONSTRUCTOR
    public Vehicle(Position pos, int speed, Terminal.Color color) {
        this.pos = pos;
        this.speed = speed;
        this.color = color;
    }

    //METHODS
    // Called every frame to update the car's state
    public void update() {
        frameCounter++;
        if (frameCounter >= speed) {
            switchPosition();
            frameCounter = 0;
        }
    }

    //Movement methods
    public void moveNorth() {
        if (pos.getRow() > 0) {
            pos = new Position(pos.getCol(), pos.getRow() - 1);
        }
    }
    public void moveWest() {
        if (pos.getCol() > 0) {
            pos = new Position(pos.getCol() - 1, pos.getRow());
        }
    }
    public void moveEast() {
        if (pos.getCol() < Field.getWidth() - 1) {
            pos = new Position(pos.getCol() + 1, pos.getRow());
        }
    }
    public void moveSouth() {
        if (pos.getRow() < Field.getHeight() - 1) {
            pos = new Position(pos.getCol(), pos.getRow() + 1);
        }
    }
    public void switchPosition() {
        // Default implementation does nothing
        // Each car type will implement its own movement pattern
    }

    // Crash logic
    public void crash() {
        crashed = true;
    }
    public boolean isCrashed() {
        return crashed;
    }

    //Getters
    public Position getPos() {
        return pos;
    }
    public Terminal.Color getColor() {
        return color;
    }
}
package io.codeforall.bootcamp;

import io.codeforall.bootcamp.cars.Vehicle;
import io.codeforall.bootcamp.cars.VehicleFactory;
import io.codeforall.bootcamp.cars.VehicleType;
import io.codeforall.bootcamp.field.Field;

public class Game {

    public static final int MANUFACTURED_CARS = 50;

    /** Container of Cars */
    private Vehicle[] vehicles;

    /** Animation delay */
    private int delay;

    public Game(int cols, int rows, int delay) {

        Field.init(cols, rows);
        this.delay = delay;

    }

    /**
     * Creates a bunch of cars and randomly puts them in the field
     */
    public void init() {

        // Initialize the cars array
        vehicles = new Vehicle[MANUFACTURED_CARS];
        int cols = Field.getWidth();
        int rows = Field.getHeight();

        //Fill the cars array with random cars
        for (int i = 0; i < vehicles.length; i++) {
            int col = (int) (Math.random() * cols);
            int row = (int) (Math.random() * rows);

            // Pick a random car type
            int pick = (int) (Math.random() * 3); // 0, 1, or 2
            VehicleType type = switch (pick) {
                case 0 -> VehicleType.BICYCLE;
                case 1 -> VehicleType.NINJA;
                default -> VehicleType.JESKO;
            };
            // Create and store the car
            vehicles[i] = VehicleFactory.getNewVehicle(type, col, row);
        }

        Field.draw(vehicles);
    }

    /**
     * Starts the animation
     *
     * @throws InterruptedException
     */
    public void start() throws InterruptedException {

        while (true) {

            // Pause for a while
            Thread.sleep(delay);

            // Move all cars
            moveAllCars();

            // Update screen
            Field.draw(vehicles);
        }

    }

    // Moves all cars in the field
    private void moveAllCars() {
        // Move non crashed cars
        for (Vehicle vehicle : vehicles){
            if (!vehicle.isCrashed()) {
                vehicle.update();
            }
        }

        // Detect collisions between all cars
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle a = vehicles[i];
            if (a == null) continue;

            for (int j = i + 1; j < vehicles.length; j++) {
                Vehicle b = vehicles[j];
                if (b == null) continue;

                // Compare positions
                if (a.getPos().getCol() == b.getPos().getCol() &&
                a.getPos().getRow() == b.getPos().getRow()) {

                    // If either car is not crashed, the other one crashes too
                    if (!a.isCrashed() || !b.isCrashed()) {
                        a.crash();
                        b.crash();
                    }
                }
            }
        }
    }


}

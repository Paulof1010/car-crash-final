package io.codeforall.bootcamp.cars;

public class VehicleFactory {

    // Factory method to create new car instances based on the vehicle type
    public static Vehicle getNewVehicle(VehicleType type, int col, int row) {
        return switch (type) {
            case BICYCLE -> new Bicycle(col, row);
            case NINJA -> new Ninja(col, row);
            case JESKO -> new Jesko(col, row);
        };
    }
}

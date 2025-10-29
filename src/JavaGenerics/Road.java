package JavaGenerics;

import java.util.ArrayList;
import java.util.List;

public class Road {
    public List<Vehicle<? extends Human>> vehiclesInRoad = new ArrayList<>();

    public void addVehicleToRoad(Vehicle<? extends Human> vehicle) {
        vehiclesInRoad.add(vehicle);
        System.out.println("На дорогу додано: " + vehicle.getClass().getSimpleName());
    }

    public int getCountOfHumansInCars() {
        int totalHumans = 0;
        for (Vehicle<? extends Human> vehicle : vehiclesInRoad) {
            if (vehicle instanceof Car) {
                totalHumans += vehicle.getOccupiedSeats();
            }
        }
        return totalHumans;
    }

    public int getCountOfAllHumans() {
        int totalHumans = 0;
        for (Vehicle<? extends Human> vehicle : vehiclesInRoad) {
            totalHumans += vehicle.getOccupiedSeats();
        }
        return totalHumans;
    }
}
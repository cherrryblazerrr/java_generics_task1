package JavaGenerics;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {

    private final int maxCapacity;
    private final List<T> passengers;

    public Vehicle(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        this.passengers = new ArrayList<>();
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public List<T> getPassengers() {
        return passengers;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void addPassenger(T passenger) {
        if (getOccupiedSeats() >= maxCapacity) {
            throw new VehicleMaxCapacityException(
                    "Усі місця зайняті (" + maxCapacity + "). Пасажир " + passenger.getName() + " не може сісти."
            );
        }
        passengers.add(passenger);
        System.out.println("Посадка: " + passenger.getName() + " сів у " + this.getClass().getSimpleName());
    }

    public void dropOffPassenger(T passenger) {
        boolean removed = passengers.remove(passenger);
        if (!removed) {
            throw new PassengerNotFoundException(
                    "Пасажир " + passenger.getName() + " не сидить у " + this.getClass().getSimpleName()
            );
        }
        System.out.println("Висадка: " + passenger.getName() + " вийшов з " + this.getClass().getSimpleName());
    }
}
package JavaGenerics.Tests;

import JavaGenerics.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExceptionTest {

    @Test
    void testAddPassengerThrowsExceptionWhenFull() {
        Taxi taxi = new Taxi(2);
        taxi.addPassenger(new Human("Перший"));
        taxi.addPassenger(new Human("Другий"));

        VehicleMaxCapacityException exception = assertThrows(
                VehicleMaxCapacityException.class,
                () -> taxi.addPassenger(new Human("Третій"))
        );

        assertTrue(exception.getMessage().contains("Усі місця зайняті"));
    }

    @Test
    void testDropOffPassengerThrowsExceptionWhenPassengerNotFound() {
        Bus bus = new Bus(20);
        Human passenger = new Human("Неіснуючий");

        PassengerNotFoundException exception = assertThrows(
                PassengerNotFoundException.class,
                () -> bus.dropOffPassenger(passenger)
        );

        assertTrue(exception.getMessage().contains("не сидить"));
    }

    @Test
    void testDropOffSuccessWhenPassengerExists() {
        Bus bus = new Bus(20);
        Human passenger = new Human("Існуючий");
        bus.addPassenger(passenger);

        assertDoesNotThrow(() -> bus.dropOffPassenger(passenger));
    }

    @Test
    void testFireTruckExceptionWhenFull() {
        FireTruck fireTruck = new FireTruck(1);
        fireTruck.addPassenger(new Firefighter("Перший"));

        assertThrows(VehicleMaxCapacityException.class, () -> {
            fireTruck.addPassenger(new Firefighter("Другий"));
        });
    }
}

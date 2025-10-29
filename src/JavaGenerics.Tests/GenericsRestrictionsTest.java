package JavaGenerics.Tests;

import JavaGenerics.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GenericsRestrictionsTest {

    @Test
    void testBusCanCarryAnyHuman() {
        Bus bus = new Bus(20);

        bus.addPassenger(new Human("Звичайний пасажир"));
        bus.addPassenger(new Policeman("Поліцейський"));
        bus.addPassenger(new Firefighter("Пожежник"));

        assertEquals(3, bus.getOccupiedSeats());
    }

    @Test
    void testTaxiCanCarryAnyHuman() {
        Taxi taxi = new Taxi(4);

        taxi.addPassenger(new Human("Пасажир"));
        taxi.addPassenger(new Policeman("Офіцер"));

        assertEquals(2, taxi.getOccupiedSeats());
    }

    @Test
    void testFireTruckCanOnlyCarryFirefighters() {
        FireTruck fireTruck = new FireTruck(7);

        fireTruck.addPassenger(new Firefighter("Пожежник Петро"));
        assertEquals(1, fireTruck.getOccupiedSeats());

    }

    @Test
    void testPoliceCarCanOnlyCarryPolicemen() {
        PoliceCar policeCar = new PoliceCar(4);

        policeCar.addPassenger(new Policeman("Офіцер Іван"));
        assertEquals(1, policeCar.getOccupiedSeats());
    }

    @Test
    void testCarCanCarryAnyHuman() {
        Car<Human> car = new Car<>(4);

        car.addPassenger(new Human("Пасажир"));
        car.addPassenger(new Policeman("Поліцейський"));
        car.addPassenger(new Firefighter("Пожежник"));

        assertEquals(3, car.getOccupiedSeats());
    }
}
package JavaGenerics.Tests;

import JavaGenerics.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehicleCapacityTest {

    private Bus bus;
    private Taxi taxi;
    private FireTruck fireTruck;
    private PoliceCar policeCar;

    @BeforeEach
    void setUp() {
        bus = new Bus(20);
        taxi = new Taxi(4);
        fireTruck = new FireTruck(7);
        policeCar = new PoliceCar(4);
    }

    @Test
    void testBusCapacity() {
        assertEquals(20, bus.getMaxCapacity());
        assertEquals(0, bus.getOccupiedSeats());
    }

    @Test
    void testTaxiOccupiedSeatsAfterAddingPassengers() {
        Human passenger1 = new Human("Іван");
        Human passenger2 = new Human("Марія");

        taxi.addPassenger(passenger1);
        taxi.addPassenger(passenger2);

        assertEquals(2, taxi.getOccupiedSeats());
    }

    @Test
    void testFireTruckSeatsAfterDisembark() {
        Firefighter firefighter = new Firefighter("Олексій");
        fireTruck.addPassenger(firefighter);
        fireTruck.dropOffPassenger(firefighter);

        assertEquals(0, fireTruck.getOccupiedSeats());
    }

    @Test
    void testPoliceCarPassengerList() {
        Policeman policeman = new Policeman("Сергій");
        policeCar.addPassenger(policeman);

        assertEquals(1, policeCar.getPassengers().size());
        assertEquals("Сергій", policeCar.getPassengers().getFirst().getName());
    }
}
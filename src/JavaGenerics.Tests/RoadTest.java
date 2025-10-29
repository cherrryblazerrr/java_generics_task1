package JavaGenerics.Tests;

import JavaGenerics.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoadTest {

    @Test
    void testRoadGetCountOfAllHumans() {
        Road road = new Road();

        Bus bus = new Bus(20);
        bus.addPassenger(new Human("Пасажир 1"));
        bus.addPassenger(new Human("Пасажир 2"));

        PoliceCar policeCar = new PoliceCar(4);
        policeCar.addPassenger(new Policeman("Офіцер 1"));

        FireTruck fireTruck = new FireTruck(5);
        fireTruck.addPassenger(new Firefighter("Пожежник 1"));
        fireTruck.addPassenger(new Firefighter("Пожежник 2"));

        road.addVehicleToRoad(bus);
        road.addVehicleToRoad(policeCar);
        road.addVehicleToRoad(fireTruck);

        assertEquals(5, road.getCountOfAllHumans());
    }

    @Test
    void testRoadGetCountOfHumansInCars() {
        Road road = new Road();

        Car<Human> car = new Car<>(4);
        car.addPassenger(new Human("Водій"));

        Bus bus = new Bus(20);
        bus.addPassenger(new Human("Пасажир"));

        road.addVehicleToRoad(car);
        road.addVehicleToRoad(bus);

        assertEquals(1, road.getCountOfHumansInCars());
    }

    @Test
    void testRoadWithEmptyVehicles() {
        Road road = new Road();

        road.addVehicleToRoad(new Bus(20));
        road.addVehicleToRoad(new PoliceCar(4));

        assertEquals(0, road.getCountOfAllHumans());
    }

    @Test
    void testRoadAddVehicleAcceptsAllTypes() {
        Road road = new Road();

        road.addVehicleToRoad(new Bus(20));
        road.addVehicleToRoad(new Taxi(4));
        road.addVehicleToRoad(new PoliceCar(4));
        road.addVehicleToRoad(new FireTruck(7));
        road.addVehicleToRoad(new Car<>(4));

        assertEquals(5, road.vehiclesInRoad.size());
    }

    @Test
    void testRoadWildcardWorksWithAllVehicles() {
        Road road = new Road();

        Vehicle<Human> bus = new Bus(20);
        Vehicle<Policeman> policeCar = new PoliceCar(4);
        Vehicle<Firefighter> fireTruck = new FireTruck(7);

        road.addVehicleToRoad(bus);
        road.addVehicleToRoad(policeCar);
        road.addVehicleToRoad(fireTruck);

        assertEquals(3, road.vehiclesInRoad.size());
    }
}
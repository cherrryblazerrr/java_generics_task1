package JavaGenerics;

public class Bus extends Vehicle<Human> {
    public Bus(int capacity) {
        super(capacity);
    }
}

package JavaGenerics;

public class PoliceCar extends Car<Policeman> {
    public PoliceCar(int capacity) {
        super(capacity);
    }
}

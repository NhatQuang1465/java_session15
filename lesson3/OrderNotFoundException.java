package lesson3;

public class OrderNotFoundException
        extends Exception {

    public OrderNotFoundException(String message) {
        super(message);
    }
}
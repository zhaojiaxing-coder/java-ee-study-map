package Demo1;

public class InvalidNumberException extends RuntimeException {

    public InvalidNumberException(String message) {
        super(message);
    }

    public InvalidNumberException() {
    }
}

package encapsulation;

public class InvalidPinException extends RuntimeException {
    public InvalidPinException(String pinNotFound) {
        super(pinNotFound);
    }
}

public class InvalidCountryException extends Exception {
    public InvalidCountryException() {
        super("Invalid country. Only India is allowed.");
    }

    public InvalidCountryException(String message) {
        super(message);
    }
}
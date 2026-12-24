/** BONUS 3 (exception handling): our own error, with a clear message for the user. */
public class RentalException extends RuntimeException {

    public RentalException(String message) {
        super(message);
    }
}

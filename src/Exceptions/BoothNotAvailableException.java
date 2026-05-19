package Exceptions;

public class BoothNotAvailableException extends RuntimeException {
    public BoothNotAvailableException() {
        super("Sorry No Booths are Currently Free");
    }
}

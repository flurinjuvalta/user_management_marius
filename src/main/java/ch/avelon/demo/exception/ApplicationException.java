package ch.avelon.demo.exception;

public class ApplicationException extends RuntimeException {
    public int responseCode;

    public ApplicationException(int responseCode, String message) {
        super(message);
        this.responseCode = responseCode;
    }
}

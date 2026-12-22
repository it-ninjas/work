package ch.sbb.tafy.quote.v8.exception;

/**
 * Exception thrown when request validation fails.
 */
public class InvalidRequestException extends RuntimeException {

    public InvalidRequestException(String message) {
        super(message);
    }
}


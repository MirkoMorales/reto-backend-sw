package org.sw.retobackendsw.exception;

public class ForcedErrorException extends RuntimeException {
    public ForcedErrorException(String message) {
        super(message);
    }
}
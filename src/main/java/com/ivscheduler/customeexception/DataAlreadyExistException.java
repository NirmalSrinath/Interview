package com.ivscheduler.customeexception;

public class DataAlreadyExistException extends RuntimeException {

    // A recommended field for serialization, though not strictly required for basic functionality
    private static final long serialVersionUID = 1L;

    /**
     * Constructor with a message.
     * @param message The detail message explaining the reason for the exception.
     */
    public DataAlreadyExistException(String message) {
        super(message);
    }

    /**
     * Constructor with a message and a cause (the underlying exception that caused this one).
     * @param message The detail message.
     * @param cause The cause of the exception.
     */
    public DataAlreadyExistException(String message, Throwable cause) {
        super(message, cause);
    }
}


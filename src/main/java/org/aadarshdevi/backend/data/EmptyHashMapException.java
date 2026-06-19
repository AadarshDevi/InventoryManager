package org.aadarshdevi.backend.data;

public class EmptyHashMapException extends RuntimeException {
    public EmptyHashMapException() {
        super("HashMap is empty.");
    }
}

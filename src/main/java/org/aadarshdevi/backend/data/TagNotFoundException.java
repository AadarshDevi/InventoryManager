package org.aadarshdevi.backend.data;

public class TagNotFoundException extends RuntimeException {
    public TagNotFoundException(String tag) {
        super("Key not found: " + tag);
    }
}

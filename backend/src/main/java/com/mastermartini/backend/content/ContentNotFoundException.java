package com.mastermartini.backend.content;

public class ContentNotFoundException extends RuntimeException {

    public ContentNotFoundException(String id) {
        super("No existe el contenido " + id);
    }
}

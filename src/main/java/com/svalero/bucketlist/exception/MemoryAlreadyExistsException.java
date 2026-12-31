package com.svalero.bucketlist.exception;

public class MemoryAlreadyExistsException extends Exception{

    public MemoryAlreadyExistsException() {
        super("This memory exists already");
    }
}

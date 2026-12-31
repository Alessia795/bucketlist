package com.svalero.bucketlist.exception;

public class MemoryNotFoundException extends Exception{

    public MemoryNotFoundException() {
        super("Memory not found");
    }
}

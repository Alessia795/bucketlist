package com.svalero.bucketlist.exception;

public class CompanionAlreadyExistsException extends Exception{

    public CompanionAlreadyExistsException() {
        super("This companion exist already");
    }
}

package com.svalero.bucketlist.exception;

public class UserAlreadyExistsException extends Exception{

    public UserAlreadyExistsException() {
        super("This user is already defined");
    }
}

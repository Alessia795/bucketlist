package com.svalero.bucketlist.exception;

public class WishAlreadyExistsException extends Exception{

    public WishAlreadyExistsException() {
        super("This wish is already in your bucketlist");
    }
}

package com.svalero.bucketlist.exception;

public class WishNotFoundException extends Exception{

    public WishNotFoundException() {
        super("Wish not found");
    }
}

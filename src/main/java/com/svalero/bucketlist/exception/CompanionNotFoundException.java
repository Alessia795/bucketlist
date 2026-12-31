package com.svalero.bucketlist.exception;

public class CompanionNotFoundException extends Exception{

    public CompanionNotFoundException() {
        super("Companion not found");
    }
}

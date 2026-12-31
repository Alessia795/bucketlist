package com.svalero.bucketlist.exception;

public class ExpenseNotFoundException extends Exception{

    public ExpenseNotFoundException() {
        super("Expense not found");
    }
}

package com.test.exception;

public class LowBalance extends RuntimeException {

    public LowBalance(){
        super("Insufficient fasTag balance please recharge ");
    }

    public LowBalance(String message){
        super(message);
    }
}

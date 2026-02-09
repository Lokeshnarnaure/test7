package com.test.controller;

public class PlatinumAccount {
    public void rateOfInterest(){
        System.out.println("6%");
    }

    public static void main(String[] args) {
        GoldAccount g = new GoldAccount();
        g.rateOfInterest();
        g.onlineBanking();

        PlatinumAccount p = new PlatinumAccount();
        p.rateOfInterest();

    }
}

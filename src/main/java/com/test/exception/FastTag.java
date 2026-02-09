package com.test.exception;

import java.util.Scanner;

public class FastTag {
    public static void main(String[] args) {
        int availableBalance = 50;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the total amount ");
        int amount = scan.nextInt();

       try{
           if(amount > availableBalance){
               throw new LowBalance();
           }
           System.out.println("Payment successful");
       }catch (LowBalance e){
           System.out.println("Transaction failed");
           System.out.println(e.getMessage());
       }
    }
}

package com.test.practies;

public class A {
    public static void main(String[] args) {
        int n = 12345;
        int sumOfNumber = 0;

        while (n>0){
            sumOfNumber += n%10;
            
            n = n/10;
        }
        System.out.println(sumOfNumber);
    }
    }






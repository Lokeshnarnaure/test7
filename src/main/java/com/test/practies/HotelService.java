package com.test.practies;

abstract class HotelService {

    abstract void serviceDetails();

    void commonPolicy(){
        System.out.println("All hotel booking follow the same cancellation policy ");
    }

}

 class Main{
     public static void main(String[] args) {

         HotelService hs = new BookingService();
         hs.commonPolicy();

     }
}

class BookingService extends HotelService {

    @Override
    void serviceDetails() {
        System.out.println("Booking service handles room booking and cancellation ");
    }
}

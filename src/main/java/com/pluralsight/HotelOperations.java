package com.pluralsight;

public class HotelOperations {
    public static void main(String[] args) {

        // Create a Room
        HotelRoom room1 = new HotelRoom(2, 555.00, false, false);
        System.out.println("Room available? " + room1.isAvailable());

        // Create a Reservation for a king room, 3 nights, over the weekend
        Reservation reservation1 = new Reservation("king", 3, true);

        System.out.println("Room Type: " + reservation1.getRoomType());
        System.out.println("Price per Night: $" + reservation1.getPrice());
        System.out.println("Total Nights: " + reservation1.getNumberOfNights());
        System.out.println("Weekend Stay: " + reservation1.isWeekend());
        System.out.println("Total Cost: $" + reservation1.getReservationTotal());
    }
}



package com.pluralsight;

public class Reservation {
    private String roomType; //king, double,
    private double price; //price per night
    private int numberOfNights; //how many nights are they staying
    private boolean isWeekend; //weekend stay? or no

    public Reservation(String roomType, double price, int numberOfNights, boolean isWeekend) {
        this.roomType = roomType.trim(); //Either "King" or "Double"

        if (roomType.toLowerCase().equals("king")) {
            this.price = 139.00;
        } else {
            this.price = 124.00;
        }
        this.numberOfNights = numberOfNights;
        this.isWeekend = isWeekend;
    }
    public double getPrice() {
        return price;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;

        if (roomType.toLowerCase().equals("king")) {
            this.price = 139.00;
        } else  {
            this.price = 124.00;
        }
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    public boolean isWeekend() {
        return isWeekend;
    }

    public void setWeekend(boolean weekend) {
        isWeekend = weekend;
    }

    public double getReservationTotal() {
        double upCharge = this.price; //upCharge stays the same when it's not a weekend reservation

        if (this.isWeekend) {
            upCharge *= 1.1;
        }

        return this.numberOfNights * upCharge;
    }
}


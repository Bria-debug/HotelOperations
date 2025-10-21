package com.pluralsight;

public class Reservation {
    private String roomType; //king, double,
    private double price; //price per night
    private int numberOfNights; //how many nights are they staying
    private boolean isWeekend; //weekend stay? or no

    public Reservation(String roomType, double price, int numberOfNights, boolean isWeekend) {
        this.roomType = roomType;
        this.price = price;
        this.numberOfNights = numberOfNights;
        this.isWeekend = isWeekend;

        if (roomType.equalsIgnoreCase("king")) {
            this.price = 139.00;
        } else if (roomType.equalsIgnoreCase("double")) {
            this.price = 124.00;
        }
        if (isWeekend) {
            this.price = this.price * 1.10; //10% increase
        }
    }

    public boolean isWeekend() {
        return isWeekend;
    }

    public void setWeekend(boolean weekend) {
        isWeekend = weekend;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    public double getReservationTotal() {
        double upCharge = this.price; //upCharge stays the same when it's not a weekend reservation

        if (this.isWeekend) {
            upCharge *= 1.1;
        }
        return this.numberOfNights * upCharge;
    }
}

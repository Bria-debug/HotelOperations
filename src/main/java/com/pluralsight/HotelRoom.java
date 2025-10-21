package com.pluralsight;

public class HotelRoom {
    // How many beds are in the room (e.g., 1 or 2)
    private int numberOfBeds;
    // The nightly price of the room
    private double price;
    // Whether the room is currently occupied by a guest
    private boolean occupied;
    // Whether the room needs cleaning
    private boolean dirty;


    // CONSTRUCTOR

    // This constructor sets the initial values for a Room when it's created
    public HotelRoom(int numberOfBeds, double price, boolean occupied, boolean dirty) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.occupied = occupied;
        this.dirty = dirty;
    }

    public int getNumberOfBeds() {
        return this.numberOfBeds;
    }

    public double getPrice() {
        return this.price;
    }

    public boolean isOccupied() {
        return this.occupied;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    // Derived getter
    // A room is available if it is NOT dirty and NOT occupied.
    public boolean isAvailable() {
        return !this.occupied && !this.dirty;
    }
    public void checkIn(){
        if (isAvailable()){
            this.occupied = true;
            this.dirty = true;
            System.out.println("Guest successfully checked-in");
        } else{
            System.out.println("Room is not available");
        }
        }
        public void checkOut(){
        if (this.occupied){
            this.occupied = false;
            this.dirty = true;
            System.out.println("Cleaning needed! Check out successfull");
        }


            }
    public void cleanRoom(){
        if(!this.occupied && this.dirty) {
            this.dirty = false;
            System.out.println("Room is cleaned and ready for check in");
        }else if (this.occupied){
            System.out.println("Room occupied, cannot clean.");
            }
    }

}
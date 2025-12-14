package com.example.hotel.model;

public class Room {

    private int roomId;
    private String roomNumber;
    private String roomType;
    private double price;
    private boolean isAvailable;

    public Room(int roomId, String roomNumber, String roomType, double price, boolean isAvailable) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "Room ID: " + roomId +
               ", Number: " + roomNumber +
               ", Type: " + roomType +
               ", Price: " + price +
               ", Available: " + (isAvailable ? "Yes" : "No");
    }
}

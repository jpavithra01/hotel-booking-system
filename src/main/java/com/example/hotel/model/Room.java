package com.example.hotel.model;

public class Room {

    private int roomId;
    private String roomNumber;
    private String roomType;
    private double price;
    private boolean available;

    public Room(int roomId, String roomNumber, String roomType, double price, boolean available) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = available;
    }

    public int getRoomId() { return roomId; }
    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
}

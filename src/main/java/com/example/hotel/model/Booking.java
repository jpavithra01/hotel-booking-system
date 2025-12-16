package com.example.hotel.model;

import java.time.LocalDate;

public class Booking {

    private int bookingId;
    private int roomId;
    private int customerId;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Booking(int bookingId, int roomId, int customerId, LocalDate checkIn, LocalDate checkOut) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.customerId = customerId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getBookingId() { return bookingId; }
    public int getRoomId() { return roomId; }
    public int getCustomerId() { return customerId; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
               ", Room ID: " + roomId +
               ", Customer ID: " + customerId +
               ", Check-in: " + checkIn +
               ", Check-out: " + checkOut;
    }
}

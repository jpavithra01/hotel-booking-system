package com.example.hotel.model;

import java.sql.Date;

public class Booking {

    private int bookingId;
    private int roomId;
    private int customerId;
    private Date checkIn;
    private Date checkOut;

    public Booking(int bookingId, int roomId, int customerId, Date checkIn, Date checkOut) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.customerId = customerId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getBookingId() { return bookingId; }
    public int getRoomId() { return roomId; }
    public int getCustomerId() { return customerId; }
    public Date getCheckIn() { return checkIn; }
    public Date getCheckOut() { return checkOut; }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
               ", Room ID: " + roomId +
               ", Customer ID: " + customerId +
               ", Check-in: " + checkIn +
               ", Check-out: " + checkOut;
    }
}

package com.example.hotel.dao;

import com.example.hotel.model.Booking;
import com.example.hotel.util.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;




public class BookingDAO {

    // Add Booking
    public void addBooking(Booking b) {

        String sql = "INSERT INTO bookings (room_id, customer_id, checkin_date, checkout_date) VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, b.getRoomId());
            ps.setInt(2, b.getCustomerId());
            ps.setDate(3,Date.valueOf (b.getCheckIn()));
            ps.setDate(4,Date.valueOf (b.getCheckOut()));

            ps.executeUpdate();
            System.out.println("✔ Room booked successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Bookings
    public ArrayList<Booking> getAllBookings() {

        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                LocalDate checkIn = rs.getDate("checkin_date").toLocalDate();
                LocalDate checkOut = rs.getDate("checkout_date").toLocalDate();
                
                list.add(new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("room_id"),
                        rs.getInt("customer_id"),
                        checkIn,
                        checkOut
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ⭐ VACATE ROOM
    public void vacateRoom(int bookingId) {

        String getRoomSql = "SELECT room_id FROM bookings WHERE booking_id = ?";
        String deleteSql = "DELETE FROM bookings WHERE booking_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps1 = con.prepareStatement(getRoomSql);
             PreparedStatement ps2 = con.prepareStatement(deleteSql)) {

            ps1.setInt(1, bookingId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int roomId = rs.getInt("room_id");

                ps2.setInt(1, bookingId);
                ps2.executeUpdate();

                // Mark room available
                new RoomDAO().markRoomAvailable(roomId);

                System.out.println("✔ Room vacated successfully!");
            } else {
                System.out.println("❌ Booking ID not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

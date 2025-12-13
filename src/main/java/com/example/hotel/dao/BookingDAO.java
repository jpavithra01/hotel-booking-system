package com.example.hotel.dao;

import com.example.hotel.model.Booking;
import com.example.hotel.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;

public class BookingDAO {

    public void addBooking(Booking b) {

        String sql = "INSERT INTO bookings (room_id, customer_id, checkin_date, checkout_date) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, b.getRoomId());
            ps.setInt(2, b.getCustomerId());
            ps.setDate(3, b.getCheckIn());
            ps.setDate(4, b.getCheckOut());

            ps.executeUpdate();
            System.out.println("✔ Room booked successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Booking> getAllBookings() {

        ArrayList<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Booking b = new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("room_id"),
                        rs.getInt("customer_id"),
                        rs.getDate("checkin_date"),
                        rs.getDate("checkout_date")
                );
                list.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}

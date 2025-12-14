package com.example.hotel.dao;

import com.example.hotel.model.Room;
import com.example.hotel.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;

public class RoomDAO {

    // Add Room
    public void addRoom(String number, String type, double price) {

        String sql = "INSERT INTO rooms (room_number, room_type, price, is_available) VALUES (?, ?, ?, true)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, number);
            ps.setString(2, type);
            ps.setDouble(3, price);
            ps.executeUpdate();

            System.out.println("✔ Room added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Rooms
    public ArrayList<Room> getAllRooms() {

        ArrayList<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_number"),
                        rs.getString("room_type"),
                        rs.getDouble("price"),
                        rs.getBoolean("is_available")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ⭐ NEW METHOD: Mark room available (used during vacate)
    public void markRoomAvailable(int roomId) {

        String sql = "UPDATE rooms SET is_available = true WHERE room_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

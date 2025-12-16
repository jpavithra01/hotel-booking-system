package com.example.hotel.dao;

import com.example.hotel.model.Customer;
import com.example.hotel.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;

public class CustomerDAO {

    public void addCustomer(String name, String phone, String email) {

        String sql = "INSERT INTO customers (name, phone, email) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.executeUpdate();

            System.out.println("✔ Customer added successfully!");
        }
        catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("❌ Customer already exists with same phone or email!");


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Customer> getAllCustomers() {

        ArrayList<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}


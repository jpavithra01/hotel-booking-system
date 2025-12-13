package com.example.hotel.util;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        Connection con = DBUtil.getConnection();
        if (con != null) {
            System.out.println("✅ Successfully connected to MySQL database!");
        } else {
            System.out.println("❌ Connection failed!");
        }
    }
}

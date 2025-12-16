package com.example.hotel.util;

import java.sql.*;
import java.util.Properties;
import java.io.InputStream;

public class DBUtil {

    public static Connection getConnection() {

        try {
            Properties props = new Properties();
            InputStream in = DBUtil.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            props.load(in);

            return DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.user"),
                    props.getProperty("db.password")
            );

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

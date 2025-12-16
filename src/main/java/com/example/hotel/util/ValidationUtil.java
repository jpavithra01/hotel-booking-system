package com.example.hotel.util;

public class ValidationUtil {

    public static boolean isValidPhone(String phone) {
        return phone.matches("^[0-9]{10,15}$");
    }

    public static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}

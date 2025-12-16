package com.example.hotel.ui;

import com.example.hotel.dao.*;
import com.example.hotel.util.*;


import com.example.hotel.model.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import java.util.Scanner;

public class MainUI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RoomDAO roomDAO = new RoomDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        BookingDAO bookingDAO = new BookingDAO();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {

            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. Add Room");
            System.out.println("2. Add Customer");
            System.out.println("3. Book Room");
            System.out.println("4. View Rooms");
            System.out.println("5. View Customers");
            System.out.println("6. View Bookings");
            System.out.println("7. Vacate Room");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Room Number: ");
                    String number = sc.next();
                    System.out.print("Room Type: ");
                    String type = sc.next();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    roomDAO.addRoom(number, type, price);
                    break;

                case 2:
                    System.out.print("Customer Name: ");
                    String name = sc.next();
                

                    String phone;
                    do {
                        System.out.print("Phone (10-15 digits): ");
                        phone = sc.next();
                        if (!ValidationUtil.isValidPhone(phone))
                            System.out.println("❌ Invalid phone! Enter only digits, 10-15 characters.");
                    } while (!ValidationUtil.isValidPhone(phone));

                    String email;
                    do {
                        System.out.print("Email: ");
                        email = sc.next();
                        if (!ValidationUtil.isValidEmail(email))
                            System.out.println("❌ Invalid email format!");
                    } while (!ValidationUtil.isValidEmail(email));

                    customerDAO.addCustomer(name, phone, email);
                    break;

                case 3:
                	try {
                        System.out.print("Room ID: ");
                        int roomId = sc.nextInt();

                        System.out.print("Customer ID: ");
                        int customerId = sc.nextInt();

                        System.out.print("Check-in Date (yyyy-MM-dd): ");
                        LocalDate checkIn = LocalDate.parse(sc.next(), formatter);

                        System.out.print("Check-out Date (yyyy-MM-dd): ");
                        LocalDate checkOut = LocalDate.parse(sc.next(), formatter);

                        if (checkOut.isBefore(checkIn)) {
                            System.out.println("❌ Check-out date must be after check-in date.");
                            break;
                        }

                        bookingDAO.addBooking(
                                new Booking(0, roomId, customerId, checkIn, checkOut)
                        );

                    } catch (DateTimeParseException e) {
                        System.out.println("❌ Invalid date format or invalid date!");
                        System.out.println("✔ Please enter date like: 2025-12-25");
                    }
                    break;

                case 4:
                    for (Room r : roomDAO.getAllRooms())
                        System.out.println(r);
                    break;

                case 5:
                    for (Customer c : customerDAO.getAllCustomers())
                        System.out.println(c);
                    break;

                case 6:
                    List<Booking> bookings = bookingDAO.getAllBookings();

                    if (bookings.isEmpty()) {
                        System.out.println("❌ No bookings found.");
                    } else {
                        for (Booking b : bookings) {
                            System.out.println(
                                "Booking ID: " + b.getBookingId() +
                                ", Room ID: " + b.getRoomId() +
                                ", Customer ID: " + b.getCustomerId() +
                                ", Check-in: " + b.getCheckIn() +
                                ", Check-out: " + b.getCheckOut()
                            );
                        }
                    }
                    break;


                case 7:
                    System.out.print("Enter Booking ID to vacate: ");
                    int bookingId = sc.nextInt();
                    bookingDAO.vacateRoom(bookingId);
                    break;

                case 8:
                    System.out.println("Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

package com.example.hotel.ui;

import com.example.hotel.dao.*;
import com.example.hotel.model.*;

import java.sql.Date;
import java.util.Scanner;

public class MainUI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RoomDAO roomDAO = new RoomDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        BookingDAO bookingDAO = new BookingDAO();

        while (true) {

            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. Add Room");
            System.out.println("2. Add Customer");
            System.out.println("3. Book Room");
            System.out.println("4. View Rooms");
            System.out.println("5. View Customers");
            System.out.println("6. View Bookings");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                System.out.print("Room Number: ");
                String rn = sc.nextLine();
                System.out.print("Type: ");
                String type = sc.nextLine();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                roomDAO.addRoom(rn, type, price);
                break;

            case 2:
                System.out.print("Customer Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                customerDAO.addCustomer(name, phone, email);
                break;

            case 3:
                System.out.print("Room ID: ");
                int roomId = sc.nextInt();
                System.out.print("Customer ID: ");
                int custId = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Check-in (yyyy-mm-dd): ");
                java.sql.Date in = java.sql.Date.valueOf(sc.nextLine());
                System.out.print("Check-out (yyyy-mm-dd): ");
                java.sql.Date out = java.sql.Date.valueOf(sc.nextLine());

                bookingDAO.addBooking(
                    new com.example.hotel.model.Booking(0, roomId, custId, in, out)
                );
                break;

            case 4:
                for (com.example.hotel.model.Room r : roomDAO.getAllRooms()) {
                    System.out.println(
                        r.getRoomId() + " | " +
                        r.getRoomNumber() + " | " +
                        r.getRoomType() + " | " +
                        r.getPrice() + " | " +
                        r.isAvailable()
                    );
                }
                break;

            case 5:
                for (com.example.hotel.model.Customer c : customerDAO.getAllCustomers()) {
                    System.out.println(
                        c.getCustomerId() + " | " +
                        c.getName() + " | " +
                        c.getPhone() + " | " +
                        c.getEmail()
                    );
                }
                break;

            case 6:
                for (com.example.hotel.model.Booking b : bookingDAO.getAllBookings()) {
                    System.out.println(
                        b.getBookingId() + " | " +
                        b.getRoomId() + " | " +
                        b.getCustomerId() + " | " +
                        b.getCheckIn() + " | " +
                        b.getCheckOut()
                    );
                }
                break;

            case 7:
                System.out.println("Thank you!");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice!");
        }
}
    }
}

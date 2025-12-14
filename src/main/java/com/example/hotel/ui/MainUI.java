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
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();
                    customerDAO.addCustomer(name, phone, email);
                    break;

                case 3:
                    System.out.print("Room ID: ");
                    int roomId = sc.nextInt();
                    System.out.print("Customer ID: ");
                    int customerId = sc.nextInt();
                    System.out.print("Check-in Date (yyyy-mm-dd): ");
                    Date in = Date.valueOf(sc.next());
                    System.out.print("Check-out Date (yyyy-mm-dd): ");
                    Date out = Date.valueOf(sc.next());

                    bookingDAO.addBooking(new Booking(0, roomId, customerId, in, out));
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
                    for (Booking b : bookingDAO.getAllBookings())
                        System.out.println(b);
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

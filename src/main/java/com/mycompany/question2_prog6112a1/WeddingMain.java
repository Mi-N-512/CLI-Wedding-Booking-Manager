/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question2_prog6112a1;

import java.util.ArrayList;
import java.util.Scanner;
import com.mycompany.question2_prog6112a1.Wedding;
import com.mycompany.question2_prog6112a1.BookingDay;

/**
 *
 * @author Contributor
 */
import java.util.Scanner;

public class WeddingMain {

    /**
     * This program enables users to input specific details for weddings,
     * including the names of the bride and groom, the date of the wedding, the
     * chosen venue (either a garden or a lake), and the number of expected
     * guests; it then generates Wedding and BookingDay objects based on the
     * provided information, ultimately presenting comprehensive details of each
     * wedding event.
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int weddingCount = 0;
        ArrayList<Wedding> weddings = new ArrayList<>(); // Use an ArrayList instead of an array
        ArrayList<BookingDay> bookings = new ArrayList<>();

        System.out.println("Welcome to the Wedding Booking Application!");
        System.out.println("===========================================");
        System.out.println("This application allows you to book weddings");
        System.out.println("and view your wedding venue reservations.");
        System.out.println("Get started by entering the details below.");
        System.out.println("Events by Tranquil Forest Haven");
        System.out.println("===========================================");

        while (true) {
            System.out.println("Enter bride's name (0 to exit): ");
            String bride = scanner.nextLine();
            String brideName = bride.substring(0, 1).toUpperCase() + bride.substring(1).toLowerCase();

            if (brideName.equals("0")) {
                break; // Exit the loop if 0 is entered
            }

            System.out.println("Enter groom's name: ");
            String groom = scanner.nextLine();
            String groomName = groom.substring(0, 1).toUpperCase() + groom.substring(1).toLowerCase();

            System.out.println("Enter wedding date (dd/mm/yyyy): ");
            String weddingDate = scanner.nextLine();

            // Validate the date format
            if (!isValidDate(weddingDate)) {
                System.out.println("Invalid date format. Please use dd/mm/yyyy format.");
                continue; // Skip this iteration and ask for input again
            }

            System.out.println("Enter venue: Lake or Garden");
            String venue = scanner.nextLine();
            // Validate venue input
            if (!venue.equalsIgnoreCase("Lake") && !venue.equalsIgnoreCase("Garden")) {
                System.out.println("Invalid venue. Please enter Lake or Garden.");
                continue; // Skip this iteration and ask for input again
            }

            System.out.println("Enter guest count: ");
            int guestCount = scanner.nextInt();

            // Consume the newline character left by nextInt()
            scanner.nextLine();

            weddings.add(new Wedding(brideName, groomName, weddingDate, venue, guestCount));
            weddingCount++;

            // Create a BookingDay object with the wedding date and venue
            if (venue.equalsIgnoreCase("Lake")) {
                bookings.add(new BookingDay(weddingDate, null, weddings.get(weddingCount - 1)));
            } else {
                bookings.add(new BookingDay(weddingDate, weddings.get(weddingCount - 1), null));
            }
        }

        scanner.close();

        System.out.println("\n");
        for (int i = 0; i < weddingCount; i++) {
            System.out.println("Wedding " + (i + 1) + ":");
            System.out.println(bookings.get(i));
            System.out.println("Total Cost: $" + bookings.get(i).calculateTotalCost());
            System.out.println("\n");
        }

    }

    // Validate date format (dd/mm/yyyy)
    private static boolean isValidDate(String date) {
        String[] parts = date.split("/");
        if (parts.length != 3) {
            return false;
        }

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        return (day >= 1 && day <= 31) && (month >= 1 && month <= 12);
    }

}

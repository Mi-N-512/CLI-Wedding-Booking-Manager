/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question2_prog6112a1;

/**
 *
 * @author Contributor
 */
public class BookingDay extends Event {

    private final Wedding garden;
    private final Wedding lake;

    // Constructor for BookingDay class
    public BookingDay(String bookingDate, Wedding garden, Wedding lake) {
        super("", "", bookingDate, "", 0);
        this.garden = garden;
        this.lake = lake;
    }

    // Method to check if the venues are overbooked
    public String getOverbooked() {
        StringBuilder result = new StringBuilder();

        if (garden != null && garden.getGuestCount() > 130) {
            result.append("Garden is overbooked by ").append(garden.getGuestCount() - 130).append(" guests\n");
        }

        if (lake != null && lake.getGuestCount() > 160) {
            result.append("Lake is overbooked by ").append(lake.getGuestCount() - 160).append(" guests\n");
        }

        return result.toString();
    }
    
    
    public double calculateTotalCost() {
    double costPerGuest = 15.0;
    double venueCost = 0.0;

    if (garden != null) {
        venueCost = 978.0;
    } else if (lake != null) {
        venueCost = 1465.0;
    }

    int totalGuests = (garden != null ? garden.getGuestCount() : 0) + (lake != null ? lake.getGuestCount() : 0);
    double totalCost = totalGuests * costPerGuest + venueCost;
  
    return totalCost;
}

    

    @Override
public String toString() {
    StringBuilder result = new StringBuilder();

    if (garden != null) {
        result.append(garden.toString()).append("\nGarden booked\n");
    }

    if (lake != null) {
        result.append(lake.toString()).append("\nLake booked\n");
    }

    if (lake == null && garden == null) {
        result.append("Garden and Lake empty\n");
    }

    return result.append(getOverbooked()).toString();
}

}

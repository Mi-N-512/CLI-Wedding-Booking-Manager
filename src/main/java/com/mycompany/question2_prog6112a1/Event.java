/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question2_prog6112a1;

/**
 *
 * @author Contributor
 */
public class Event {
    private  String bride;
    private  String groom;
    private  String weddingDate;
    private  String venue;
    private  int guestCount;

    // Constructor for Event class
    public Event(String bride, String groom, String weddingDate, String venue, int guestCount) {
        this.bride = bride;
        this.groom = groom;
        this.weddingDate = weddingDate;
        this.venue = venue;
        this.guestCount = guestCount;
    }

    // Getters for Event class
    public String getWeddingDate() {
        return weddingDate;
    }

    public String getVenue() {
        return venue;
    }

    public int getGuestCount() {
        return guestCount;
    }

  
  @Override
public String toString() {
    return "Event" +
            "\nBride : " + bride +
            "\nGroom : " + groom +
            "\nWedding Date : " + weddingDate +
            "\nVenue : " + venue +
            "\nGuestCount : " + guestCount;
}

}

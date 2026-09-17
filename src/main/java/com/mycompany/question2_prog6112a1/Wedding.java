/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question2_prog6112a1;

/**
 *
 * @author Contributor
 */
public class Wedding extends Event {
     // Constructor for Wedding class
    public Wedding(String bride, String groom, String weddingDate, String venue, int guestCount) {
        super(bride, groom, weddingDate, venue, guestCount);
        switch (venue) {
            case "Lake":
                venue = "Lake";
                break;
            case "Garden":
                venue = "Garden";
                break;
        }
    }

    @Override
    public String toString() {
        return "Wedding Provided by Tranquil Forest Haven\n" + super.toString();
    }
}

  

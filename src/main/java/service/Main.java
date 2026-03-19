package service;


import java.time.LocalDateTime;

import model.CarType;
import model.Reservation;

public class Main {
    public static void main(String[] args) {
        RentalService rentalService = new RentalService();
        
        System.out.println("Attempting to book a Van...");
        rentalService.makeReservation(CarType.VAN, LocalDateTime.now(), 3)
            .ifPresentOrElse(
                res -> System.out.println("Success! Reservation ID: " + res.getId()),
                () -> System.out.println("Failed: No Vans available.")
            );
            
        System.out.println("Attempting to book another Van (Limited to 1)...");
        rentalService.makeReservation(CarType.VAN, LocalDateTime.now(), 1)
            .ifPresentOrElse(
                res -> System.out.println("Success! Reservation ID: " + res.getId()),
                () -> System.out.println("Correctly failed: Van is already booked.")
            );
    }
}

package service;

import org.junit.jupiter.api.Test;

import model.CarType;
import model.Reservation;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

class RentalServiceTest {
    private final RentalService service = new RentalService();

    @Test
    void testSuccessfulReservation() {
        var res = service.makeReservation(CarType.VAN, LocalDateTime.now(), 2);
        assertTrue(res.isPresent(), "Should be able to book the only Van available");
    }

    @Test
    void testFailsWhenNoInventory() {
        LocalDateTime start = LocalDateTime.now();
        service.makeReservation(CarType.VAN, start, 2); // Book the only van
        
        var secondRes = service.makeReservation(CarType.VAN, start, 1);
        assertTrue(secondRes.isEmpty(), "Should fail because the only Van is already booked for these dates");
    }
}

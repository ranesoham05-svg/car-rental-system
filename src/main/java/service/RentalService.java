package service;

import java.time.LocalDateTime;
import java.util.*;

import model.CarType;
import model.Reservation;

public class RentalService {
    // Inventory: CarType -> Total count available in fleet
    private final Map<CarType, Integer> inventory = new EnumMap<>(CarType.class);
    // Active reservations
    private final List<Reservation> reservations = Collections.synchronizedList(new ArrayList<>());

    public RentalService() {
        // Mocking the "limited number of cars" requirement
        inventory.put(CarType.SEDAN, 8);
        inventory.put(CarType.SUV, 5);
        inventory.put(CarType.VAN, 1);
    }

    public synchronized Optional<Reservation> makeReservation(CarType type, LocalDateTime start, int days) {
        if (isAvailable(type, start, days)) {
            Reservation res = new Reservation(UUID.randomUUID().toString(), type, start, days);
            reservations.add(res);
            return Optional.of(res);
        }
        return Optional.empty();
    }

    private boolean isAvailable(CarType type, LocalDateTime start, int days) {
        LocalDateTime end = start.plusDays(days);
        
        long overlappingReservations = reservations.stream()
                .filter(r -> r.getCarType() == type)
                .filter(r -> start.isBefore(r.getEndTime()) && end.isAfter(r.getStartTime()))
                .count();

        return overlappingReservations < inventory.getOrDefault(type, 0);
    }
}
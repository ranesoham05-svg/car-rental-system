package model;

import java.time.LocalDateTime;

public class Reservation {
    private final String id;
    private final CarType carType;
    private final LocalDateTime startTime;
    private final int durationDays;

    public Reservation(String id, CarType carType, LocalDateTime startTime, int durationDays) {
        this.id = id;
        this.carType = carType;
        this.startTime = startTime;
        this.durationDays = durationDays;
    }

    public LocalDateTime getEndTime() {
        return startTime.plusDays(durationDays);
    }

    public CarType getCarType() { return carType; }
    public LocalDateTime getStartTime() { return startTime; }

	public String getId() {
		return id;
	}
}

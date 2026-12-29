package org.example.parkingLotDesign;

import java.time.LocalDate;

public class Ticket {
    private final int entryGateNo;
    private final int ticketNumber;
    private final Vehicle vehicle;
    private final LocalDate entryTime;
    private final ParkingSpot parkingSpot;

    public Ticket(int entryGateNo, Vehicle vehicle, int ticketNumber, ParkingSpot ps) {
        this.entryGateNo = entryGateNo;
        this.ticketNumber = ticketNumber;
        this.vehicle = vehicle;
        this.entryTime = LocalDate.now();
        this.parkingSpot = ps;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getEntryTime() {
        return entryTime;
    }

    public int getEntryGateNo() {
        return entryGateNo;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }
}

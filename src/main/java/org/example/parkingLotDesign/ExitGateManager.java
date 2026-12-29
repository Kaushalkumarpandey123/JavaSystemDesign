package org.example.parkingLotDesign;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExitGateManager {

    private final List<ExitGate> exitGates;

    public ExitGateManager() {
        exitGates = new ArrayList<>();
    }

    public void add(ExitGate exitGate) {
        exitGates.add(exitGate);
    }

    public void remove(ExitGate exitGate) {
        exitGates.remove(exitGate);
    }

    public double exitVehicle(ExitGate exitGate, Ticket ticket) {
        ParkingSpot ps = ticket.getParkingSpot();
        ps.setVehicle(null);
        ps.setEmpty(true);

        Vehicle vehicle = ticket.getVehicle();

        double cost = calculatePrice(vehicle.getType(), ps.getPrice(), ticket.getEntryTime());

        System.out.println("Exit " + vehicle.getType() +" vehicle number : " + vehicle.getVehicleNo() +
                " parking spot :" + ps.getParkingId() + " ticket number : " + ticket.getTicketNumber() +
                " cost : " + cost);

        return cost;
    }

    private double calculatePrice(VehicleType type, double minPrice, LocalDate entryTime) {
        // add logic to calculate price
        return minPrice;
    }

}

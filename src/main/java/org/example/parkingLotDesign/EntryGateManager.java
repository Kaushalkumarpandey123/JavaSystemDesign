package org.example.parkingLotDesign;

import java.util.ArrayList;
import java.util.List;

public class EntryGateManager {

    private final List<EntryGate> entryGates;
    public static int ticketCount = 0;

    public EntryGateManager() {
        entryGates = new ArrayList<>();
    }

    public void add(EntryGate entryGate) {
        entryGates.add(entryGate);
    }

    public void remove(EntryGate entryGate) {
        entryGates.remove(entryGate);
    }

    public Ticket parkVehicle(EntryGate entryGate, Vehicle vehicle) {
        ParkingSpotManager manager = ParkingManagerRegistry.getInstance().get(vehicle.getType());
        ParkingSpot ps = manager.findAvailableParkingSpot();
        ps.setVehicle(vehicle);

        Ticket ticket = generateTicket(entryGate.gateNo(), vehicle, ps);

        System.out.println("Entry " + vehicle.getType() +" vehicle number : " + vehicle.getVehicleNo() + " has been parked at parking spot :"
                + ps.getParkingId() + " with ticket No: " + ticket.getTicketNumber());

        return ticket;
    }

    public Ticket generateTicket(int entryGateNo, Vehicle vehicle, ParkingSpot ps) {
        return new Ticket(entryGateNo, vehicle, ++ticketCount, ps);
    }

}

package org.example.parkingLotDesign;

import java.util.List;

public abstract class ParkingSpotManager {

    List<ParkingSpot> parkingSpots;

    public ParkingSpotManager(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public void addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }

    public void removeParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.remove(parkingSpot);
    }

    public ParkingSpot findAvailableParkingSpot() {
        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.isEmpty()){
                return parkingSpot;
            }
        }
        throw new RuntimeException("Parking Spot is Full");
    }

}

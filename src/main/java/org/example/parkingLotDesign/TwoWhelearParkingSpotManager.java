package org.example.parkingLotDesign;

import java.util.List;

public class TwoWhelearParkingSpotManager extends ParkingSpotManager {

    public TwoWhelearParkingSpotManager(List<ParkingSpot> parkingSpots) {
        super(parkingSpots);
    }

    public ParkingSpot findAvailableParkingSpot() {
        // can add the logic to find the nearest spot from the given gates
        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.isEmpty()){
                return parkingSpot;
            }
        }
        throw new RuntimeException("Two Wheeler Parking Spot is Full");
    }

}

package org.example.parkingLotDesign;

import java.util.List;

public class FourWhelearParkingSpotManager extends ParkingSpotManager {

    public FourWhelearParkingSpotManager(List<ParkingSpot> parkingSpots) {
        super(parkingSpots);
    }

    public ParkingSpot findAvailableParkingSpot() {
        // can add the logic to find the nearest spot from the given gates
        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.isEmpty()){
                return parkingSpot;
            }
        }
        throw new RuntimeException("Four Wheeler Parking Spot is Full");
    }

}

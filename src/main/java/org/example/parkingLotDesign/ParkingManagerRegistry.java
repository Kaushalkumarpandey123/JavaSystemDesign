package org.example.parkingLotDesign;

import java.util.HashMap;
import java.util.Map;

public class ParkingManagerRegistry {

    private final Map<VehicleType, ParkingSpotManager> objMapper = new HashMap<>();

    private static ParkingManagerRegistry instance;

    private ParkingManagerRegistry(){

    }

    public static ParkingManagerRegistry getInstance(){
        if(null == instance){
            instance = new ParkingManagerRegistry();
            return instance;
        }
        return instance;
    }

    // Method to register an object by class type
    public void register(VehicleType type, ParkingSpotManager manager) {
        objMapper.put(type, manager);
    }

    public ParkingSpotManager get(VehicleType type) {
        if (objMapper.getOrDefault(type, null) == null) {
            throw new RuntimeException("No ParkingSpotManager registered for type " + type);
        }
        return objMapper.get(type);
    }

    public Map<VehicleType, ParkingSpotManager> getObjMapper() {
        return objMapper;
    }
}

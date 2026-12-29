package org.example.parkingLotDesign;

public abstract class Vehicle {
    private final VehicleType type;
    private final int VehicleNo;

    public Vehicle(VehicleType type, int VehicleNo) {
        this.type = type;
        this.VehicleNo = VehicleNo;
    }

    protected VehicleType getType() {
        return type;
    }

    protected int getVehicleNo() {
        return VehicleNo;
    }

}
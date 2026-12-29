package org.example.parkingLotDesign;

public abstract class ParkingSpot {
    private final int parkingId;
    private boolean isEmpty;
    private Vehicle vehicle;
    protected double price;

    public ParkingSpot(int parkingId) {
        this.parkingId = parkingId;
        this.isEmpty = true;
    }

    public int getParkingId() {
        return parkingId;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean empty) {
        isEmpty = empty;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isEmpty = false;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

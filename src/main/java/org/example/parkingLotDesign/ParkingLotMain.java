package org.example.parkingLotDesign;

import java.util.ArrayList;
import java.util.List;

public class ParkingLotMain {
    public static void main(String[] args) {

        createTwoWheelerParkingSpot();
        createFourWheelerParkingSpot();

        EntryGate entryGate = new EntryGate(1);
        EntryGateManager entryGateManager = new EntryGateManager();
        entryGateManager.add(entryGate);

        ExitGate exitGate = new ExitGate(1);
        ExitGateManager exitGateManager = new ExitGateManager();
        exitGateManager.add(exitGate);

        TwoWheeler tw1 = new TwoWheeler(VehicleType.TWO_WHEALER, 11111);
        TwoWheeler tw2 = new TwoWheeler(VehicleType.TWO_WHEALER, 22222);
        TwoWheeler tw3 = new TwoWheeler(VehicleType.TWO_WHEALER, 33333);

        FourWheeler fw1 = new FourWheeler(VehicleType.FOUR_WHEALER, 66666);
        FourWheeler fw2 = new FourWheeler(VehicleType.FOUR_WHEALER, 77777);
        FourWheeler fw3 = new FourWheeler(VehicleType.FOUR_WHEALER, 88888);

        Ticket t1 = entryGateManager.parkVehicle(entryGate, tw1);
        Ticket t2 = entryGateManager.parkVehicle(entryGate, tw2);
        exitGateManager.exitVehicle(exitGate, t1);
        Ticket t3 = entryGateManager.parkVehicle(entryGate, tw3);
        exitGateManager.exitVehicle(exitGate, t2);
        Ticket t4 = entryGateManager.parkVehicle(entryGate, tw1);
        //  Ticket t5 = entryGateManager.parkVehicle(entryGate, tw2);
        System.out.println();

        Ticket tt1 = entryGateManager.parkVehicle(entryGate, fw1);
        Ticket tt2 = entryGateManager.parkVehicle(entryGate, fw2);
        exitGateManager.exitVehicle(exitGate, tt1);
        Ticket tt3 = entryGateManager.parkVehicle(entryGate, fw3);
        exitGateManager.exitVehicle(exitGate, tt2);
        Ticket tt4 = entryGateManager.parkVehicle(entryGate, fw1);
        Ticket tt5 = entryGateManager.parkVehicle(entryGate, fw2);

    }

    private static void createFourWheelerParkingSpot() {
        List<ParkingSpot> fourWheelerParkingSpots = new ArrayList<>();
        FourWhelearParkingSpot fps1 = new FourWhelearParkingSpot(201);
        FourWhelearParkingSpot fps2 = new FourWhelearParkingSpot(202);
        fourWheelerParkingSpots.add(fps1);
        fourWheelerParkingSpots.add(fps2);
        FourWhelearParkingSpotManager parkingSpotManager = new FourWhelearParkingSpotManager(fourWheelerParkingSpots);

        ParkingManagerRegistry registry = ParkingManagerRegistry.getInstance();
        registry.register(VehicleType.FOUR_WHEALER, parkingSpotManager);
    }

    private static void createTwoWheelerParkingSpot() {
        List<ParkingSpot> twoWheelerParkingSpots = new ArrayList<>();
        TwoWhelearParkingSpot tps1 = new TwoWhelearParkingSpot(101);
        TwoWhelearParkingSpot tps2 = new TwoWhelearParkingSpot(102);
        twoWheelerParkingSpots.add(tps1);
        twoWheelerParkingSpots.add(tps2);
        TwoWhelearParkingSpotManager parkingSpotManager = new TwoWhelearParkingSpotManager(twoWheelerParkingSpots);

        ParkingManagerRegistry registry = ParkingManagerRegistry.getInstance();
        registry.register(VehicleType.TWO_WHEALER, parkingSpotManager);
    }

}

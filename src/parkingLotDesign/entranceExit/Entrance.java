package parkingLotDesign.entranceExit;

import parkingLotDesign.manager.ParkingSpotManager;
import parkingLotDesign.manager.VehicleType;
import parkingLotDesign.parkingSpot.FourWheeler;
import parkingLotDesign.parkingSpot.ParkingSpot;
import parkingLotDesign.parkingSpot.TwoWheelerSpot;
import parkingLotDesign.vehicle.Vehicle;

import java.util.ArrayList;

public class Entrance {

    ParkingSpotManager manager = new ParkingSpotManager();

    public void bookParkingForVehicle(Vehicle vehicle){
        manager.bookOrReleaseParkingSlot(vehicle, true);
    }

    public static void main(String[] args){
        ParkingSpotManager manager = new ParkingSpotManager();
        ArrayList<ParkingSpot> twoWheel = new ArrayList<>();
        ArrayList<ParkingSpot> forWheel = new ArrayList<>();
//        createParkingData(twoWheel,forWheel);
        manager.setParkingSpotData(twoWheel,forWheel);
        if(manager.bookOrReleaseParkingSlot(new Vehicle(10, VehicleType.TwoWheeler), true)){
            System.out.println("Two wheeler parking spot is booked");
        }

    }

    public void createParkingData(ArrayList<ParkingSpot> twoWheel , ArrayList<ParkingSpot> fourWheel){
        // two parking for twoWheeler
        // two parking for fourWheeler

        twoWheel.add(new TwoWheelerSpot(1));
        twoWheel.add(new TwoWheelerSpot(2));

        fourWheel.add(new FourWheeler(1));
        fourWheel.add(new FourWheeler(2));


    }


}

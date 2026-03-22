package parkingLotDesign.entranceExit;

import parkingLotDesign.manager.ParkingSpotManager;
import parkingLotDesign.vehicle.Vehicle;

public class ExitGate {

    ParkingSpotManager manager = new ParkingSpotManager();

    public void exitVehicle(Vehicle vehicle){
        manager.bookOrReleaseParkingSlot(vehicle, false);
    }

}

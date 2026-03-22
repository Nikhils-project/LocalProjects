package parkingLotDesign.parkingSpot;

import parkingLotDesign.manager.VehicleType;
import parkingLotDesign.vehicle.Vehicle;

public abstract class ParkingSpot {

    int id;
    int price;
    boolean isEmpty;
    Vehicle vehicle;

    public void parkVehicle(Vehicle vehicle){
        isEmpty = false;
        this.vehicle = vehicle;
    }

    public void removeVehicle(){
        isEmpty = true;
    }

    public boolean isSlotAvailable(){
        return isEmpty;
    }

    public int getId(){
        return id;
    }



    abstract int calculatePrice(int time);

}

package parkingLotDesign.vehicle;

import parkingLotDesign.manager.VehicleType;

import java.util.Vector;

public class Vehicle {

    int id=-1;
    VehicleType type = VehicleType.None;
    int parkingSpotId=-1;

    public Vehicle(int id, VehicleType type){
        this.id = id;
        this.type = type;
    }

    public void setParkingSpotId(int id){
        parkingSpotId = id;
    }

    public int getParkingSpotId(){
        return parkingSpotId;
    }

    public int getId(){
        return id;
    }

    public VehicleType getType(){
        return type;
    }

}

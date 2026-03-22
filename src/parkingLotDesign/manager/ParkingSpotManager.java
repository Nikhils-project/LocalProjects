package parkingLotDesign.manager;

import parkingLotDesign.parkingSpot.ParkingSpot;
import parkingLotDesign.vehicle.Vehicle;

import java.util.ArrayList;

public class ParkingSpotManager {

    private  ArrayList<ParkingSpot> twoWheeler;
    private ArrayList<ParkingSpot> fourWheeler;

    private final Object lock = new Object();

    public void setParkingSpotData(ArrayList<ParkingSpot> two, ArrayList<ParkingSpot> four){
        synchronized (lock) {
            twoWheeler = two;
            fourWheeler = four;
        }
    }


    public boolean bookOrReleaseParkingSlot(Vehicle vehicle , boolean book){

        synchronized (lock){
            if(book){
                return bookParkingSlot(vehicle);
            }else{
                return releaseParkingSlot(vehicle);
            }
        }

    }

    private boolean bookParkingSlot(Vehicle vehicle){
        if(vehicle.getType()==VehicleType.FourWheeler){
            int index = findFourWheelerSlot();
            if(index==-1){
                System.out.println("All four wheeler parking slot are full");
                return false;
            }else{
                vehicle.setParkingSpotId(fourWheeler.get(index).getId());
                fourWheeler.get(index).parkVehicle(vehicle);
            }
        } else if (vehicle.getType() == VehicleType.TwoWheeler) {
            int index = findTwoWheelerSlot();
            if (index == -1) {
                System.out.println("All TWO wheeler parking slot are full");
                return false;
            } else {
                vehicle.setParkingSpotId(twoWheeler.get(index).getId());
                twoWheeler.get(index).parkVehicle(vehicle);
            }
        }
        return true;
    }

    private boolean releaseParkingSlot(Vehicle vehicle){

        if(vehicle.getType()==VehicleType.TwoWheeler){
            int index = findIndexOfParkingSpotIdForTwoWheeler(vehicle.getParkingSpotId());
            if(index==-1){
                System.out.println("This two wheeler parking spot is not available");
                return false;
            }else{
                twoWheeler.get(index).removeVehicle();
            }
        }else{
            int index = findIndexOfParkingSpotIdForFourWheeler(vehicle.getParkingSpotId());
            if(index==-1){
                System.out.println("This Four wheeler parking spot is not available");
                return false;
            }else{
                fourWheeler.get(index).removeVehicle();
            }
        }
        return true;
    }

    private int findIndexOfParkingSpotIdForTwoWheeler(int id){
        for (int i=0;i<twoWheeler.size();i++){
            if(twoWheeler.get(i).getId() == id){
                return i;
            }
        }
        return -1;
    }

    private int findIndexOfParkingSpotIdForFourWheeler(int id){
        for (int i=0;i<fourWheeler.size();i++){
            if(fourWheeler.get(i).getId() == id){
                return i;
            }
        }
        return -1;
    }

    private int findTwoWheelerSlot(){
        for(int i=0;i<twoWheeler.size();i++){
            if(twoWheeler.get(i).isSlotAvailable()){
                return i;
            }
        }

        return -1;
    }

    private int findFourWheelerSlot(){
        for(int i=0; i<fourWheeler.size();i++){
            if(fourWheeler.get(i).isSlotAvailable()){
                return i;
            }
        }

        return -1;
    }



}

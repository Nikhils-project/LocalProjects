package abstractFactoryDesignPattern;

import abstractFactoryDesignPattern.factory.VehicleFactory;
import abstractFactoryDesignPattern.factoryProvider.VehicleFactoryProvider;
import abstractFactoryDesignPattern.vehicle.Vehicle;

public class Solution {

    public static void main(String[] args){
        VehicleFactoryProvider obj = new VehicleFactoryProvider();
        VehicleFactory factory = obj.getVehicleFactory("Ordinary");
        Vehicle car = factory.getVehicle("Scorpio");
        System.out.println(car.getMileage());
    }

}

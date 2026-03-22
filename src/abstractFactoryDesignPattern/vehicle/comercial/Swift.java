package abstractFactoryDesignPattern.vehicle.comercial;

import abstractFactoryDesignPattern.vehicle.Vehicle;

public class Swift implements Vehicle {

    @Override
    public int getMileage(){
        System.out.println("Swift car mileage");
        return 28;
    }
}

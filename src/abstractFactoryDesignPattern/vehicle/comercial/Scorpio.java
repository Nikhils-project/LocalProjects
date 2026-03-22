package abstractFactoryDesignPattern.vehicle.comercial;

import abstractFactoryDesignPattern.vehicle.Vehicle;

public class Scorpio implements Vehicle {

    @Override
    public int getMileage(){
        System.out.println("Scorpio xuv mileage");
        return 14;
    }
}

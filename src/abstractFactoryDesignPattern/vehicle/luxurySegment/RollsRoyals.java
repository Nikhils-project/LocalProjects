package abstractFactoryDesignPattern.vehicle.luxurySegment;

import abstractFactoryDesignPattern.vehicle.Vehicle;

public class RollsRoyals implements Vehicle {

    @Override
    public int getMileage(){
        System.out.println("This is RollsRoyals mileage");
        return 4;
    }
}

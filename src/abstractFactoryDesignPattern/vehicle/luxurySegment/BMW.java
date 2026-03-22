package abstractFactoryDesignPattern.vehicle.luxurySegment;

import abstractFactoryDesignPattern.vehicle.Vehicle;

public class BMW implements Vehicle {
    @Override
    public int getMileage() {

        System.out.println("This is BMW mileage");
        return 6;
    }
}

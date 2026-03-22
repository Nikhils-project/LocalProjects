package abstractFactoryDesignPattern.factory;

import abstractFactoryDesignPattern.vehicle.luxurySegment.BMW;
import abstractFactoryDesignPattern.vehicle.luxurySegment.RollsRoyals;
import abstractFactoryDesignPattern.vehicle.Vehicle;

public class LuxuryFactory implements VehicleFactory{

    @Override
    public Vehicle getVehicle(String car){

        Vehicle obj;

        switch(car){
            case "BMW":
                obj = new BMW();
                break;
            case "RollsRoyals":
                obj =  new RollsRoyals();
                break;
            default:
                obj = null;
        }

        return obj;

    }

}

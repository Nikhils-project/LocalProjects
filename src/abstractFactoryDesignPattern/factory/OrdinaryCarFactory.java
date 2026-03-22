package abstractFactoryDesignPattern.factory;

import abstractFactoryDesignPattern.vehicle.comercial.Scorpio;
import abstractFactoryDesignPattern.vehicle.comercial.Swift;
import abstractFactoryDesignPattern.vehicle.Vehicle;

public class OrdinaryCarFactory implements VehicleFactory {

    @Override
    public Vehicle getVehicle(String name){
        Vehicle car;

        switch (name){

            case "Swift":
                car = new Swift();
                break;
            case "Scorpio":
                car = new Scorpio();
                break;
            default:
                car = null;
        }
        return car;
    }
}

package abstractFactoryDesignPattern.factory;

import abstractFactoryDesignPattern.vehicle.Vehicle;

public interface VehicleFactory {

    Vehicle getVehicle(String name);

}

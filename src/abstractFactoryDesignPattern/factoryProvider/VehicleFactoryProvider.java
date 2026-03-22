package abstractFactoryDesignPattern.factoryProvider;

import abstractFactoryDesignPattern.factory.LuxuryFactory;
import abstractFactoryDesignPattern.factory.OrdinaryCarFactory;
import abstractFactoryDesignPattern.factory.VehicleFactory;

public class VehicleFactoryProvider {

    public VehicleFactory getVehicleFactory(String name){

       return switch (name) {
            case "Luxury" -> new LuxuryFactory();
            case "Ordinary" -> new OrdinaryCarFactory();
            default -> null;
        };
    }

}

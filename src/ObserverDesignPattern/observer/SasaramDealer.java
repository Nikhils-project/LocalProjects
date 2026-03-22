package ObserverDesignPattern.observer;

import ObserverDesignPattern.observable.Manufacture;

public class SasaramDealer implements Dealer{

    private Manufacture manufactureObservable;

    public SasaramDealer(Manufacture manufactureObservable){
        this.manufactureObservable = manufactureObservable;
    }


    @Override
    public void update() {
        System.out.println("number of stock has been updated in Sasaram DealerShip" +manufactureObservable.getData());
    }
}

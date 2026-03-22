package ObserverDesignPattern.observer;

import ObserverDesignPattern.observable.Manufacture;

public class VaranasiDealer implements Dealer{

    private Manufacture manufactureObservable;

    public VaranasiDealer(Manufacture observable){
        manufactureObservable = observable;
    }

    @Override
    public void update() {
        System.out.println("number of stock has been updated in Varanasi Dealership " +manufactureObservable.getData());
    }
}

package ObserverDesignPattern;

import ObserverDesignPattern.observable.CarManufacture;
import ObserverDesignPattern.observable.Manufacture;
import ObserverDesignPattern.observer.SasaramDealer;
import ObserverDesignPattern.observer.VaranasiDealer;

public class Solution {

    public static void main(String[] args){
        Manufacture observable = new CarManufacture();
        VaranasiDealer vns = new VaranasiDealer(observable);
        observable.registerObserver(vns);
        observable.registerObserver(new SasaramDealer(observable));
        observable.setData(10);
        observable.setData(0);
        observable.removeObserver(vns);
        observable.setData(100);
    }
}
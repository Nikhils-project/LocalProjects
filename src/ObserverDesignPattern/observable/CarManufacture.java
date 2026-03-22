package ObserverDesignPattern.observable;

import ObserverDesignPattern.observer.Dealer;

import java.util.ArrayList;
import java.util.List;

public class CarManufacture implements Manufacture{

    private final List<Dealer> lst = new ArrayList<>();
    private int numberOfCarInStock = 0;

    @Override
    public void registerObserver(Dealer dealer) {
        lst.add(dealer);
        System.out.println("observer registered  "+lst.contains(dealer));
    }

    @Override
    public void removeObserver(Dealer dealer) {
        if(lst.contains(dealer)){
            System.out.println("this dealer is present in observer list so removing it");
            lst.remove(dealer);
            System.out.println("is dealer still present  "+ lst.contains(dealer));
        }
    }

    @Override
    public int getData() {
        return numberOfCarInStock;
    }

    private void notifyObserver(){
        for(Dealer obj:lst){
            obj.update();
        }
    }

    @Override
    public void setData(int data) {
        if(numberOfCarInStock !=data){
            numberOfCarInStock = data;
            notifyObserver();
        }
    }

}

package ObserverDesignPattern.observable;

import ObserverDesignPattern.observer.Dealer;

public interface Manufacture {

    void registerObserver(Dealer dealer);
    void removeObserver(Dealer dealer);
    int getData();
    void setData(int data);
}

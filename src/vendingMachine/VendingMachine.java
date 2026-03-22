package vendingMachine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VendingMachine {

    List<Coin> allCoin = new ArrayList<>();
    Map<Integer ,Items> items = new HashMap<>();
    int selectedProduct =-1;

    private State vendingMachineState = new IdleState();

    void initialize(){
        items.put(110, new Items(110,Products.coke,30));
        items.put(111, new Items(111,Products.sprite,40));
        items.put(112, new Items(112,Products.pepsi,60));
        items.put(113, new Items(113,Products.water,20));

    }

    int sumOfCoin(){
        int sum =0;
        for( Coin obj : allCoin){
            if(obj == Coin.one){
                sum ++;
            } else if (obj == Coin.five) {
                sum +=5;
            }else{
                sum+=10;
            }
        }

        return sum;
    }

    public void refundTotalMoney(){
        int sum = sumOfCoin();
        System.out.println("collect the cash  "+sum+"  rs");
        allCoin.clear();
        selectedProduct=-1;
    }

    public void returnExtraMoney(int usedMoney){
        int sum = sumOfCoin();
        System.out.println("collect the cash  "+(sum-usedMoney)+"  rs");
        allCoin.clear();
        selectedProduct=-1;
    }

    public State getVendingMachineState() {
        return vendingMachineState;
    }

    public void setVendingMachineState(State vendingMachineState) {
        this.vendingMachineState = vendingMachineState;
    }
}

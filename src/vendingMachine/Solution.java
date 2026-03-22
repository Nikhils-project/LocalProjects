package vendingMachine;

import java.util.Map;

public class Solution {

    public static void main(String[] args){

        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.initialize();

        System.out.println("All available products");

        for(Map.Entry<Integer,Items> obj : vendingMachine.items.entrySet()){

            String type = obj.getValue().type == Products.pepsi? "Pepsi":obj.getValue().type == Products.coke?"coke":obj.getValue().type == Products.sprite?"sprite":"water";
            System.out.print(type+"  ");

        }
        System.out.println();

        System.out.println("Clicking on Insert money button");
        State state = vendingMachine.getVendingMachineState();

        state.clickOnInsertCoinButton(vendingMachine);

        System.out.println("Inserting coin");
        state = vendingMachine.getVendingMachineState();
        state.insertCoin(vendingMachine,Coin.ten);
        state.insertCoin(vendingMachine, Coin.ten);
        state.insertCoin(vendingMachine, Coin.ten);
        state.insertCoin(vendingMachine, Coin.ten);

        System.out.println("Clicking on select product button");
        state.clickOnStartProductSelectionButton(vendingMachine);
        state = vendingMachine.getVendingMachineState();
//        System.out.println("Pressing id 110 for coke");
        System.out.println("Clicking on cancel button");
        state.clickOnCancelButton(vendingMachine);
//        state = vendingMachine.getVendingMachineState();
//        state.disperse(vendingMachine);


    }
}

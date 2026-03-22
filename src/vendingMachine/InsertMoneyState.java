package vendingMachine;

import java.util.ArrayList;
import java.util.List;

public class InsertMoneyState implements State{

    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) {
        //doNothing
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) {
        vendingMachine.allCoin.add(coin);
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) {
        vendingMachine.setVendingMachineState(new SelectProductState());
    }

    @Override
    public void clickOnCancelButton(VendingMachine vendingMachine) {
        vendingMachine.refundTotalMoney();
        vendingMachine.setVendingMachineState(new IdleState());
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) {

    }

    @Override
    public void disperse(VendingMachine vendingMachine) {

    }

    @Override
    public void returnFullMoney(VendingMachine vendingMachine) {

    }
}

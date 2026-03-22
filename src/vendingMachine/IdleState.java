package vendingMachine;

public class IdleState implements State{


    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) {
        vendingMachine.setVendingMachineState(new InsertMoneyState());
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) {
        // doNothing
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) {
        //doNothing
    }

    @Override
    public void clickOnCancelButton(VendingMachine vendingMachine) {

    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) {

    }

    @Override
    public void disperse(VendingMachine vendingMachine) {
        //doNothing
    }

    @Override
    public void returnFullMoney(VendingMachine vendingMachine) {
        //doNothing
    }
}

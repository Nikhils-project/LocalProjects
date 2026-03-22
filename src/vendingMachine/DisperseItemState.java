package vendingMachine;

public class DisperseItemState implements State{

    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) {
        //doNothing
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) {
        //doNothing
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) {
        //doNothing
    }

    @Override
    public void clickOnCancelButton(VendingMachine vendingMachine) {
        //doNothing
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) {
        //doNothing
    }

    @Override
    public void disperse(VendingMachine vendingMachine) {
        System.out.println("collect the item and remain amount left");
        vendingMachine.returnExtraMoney(vendingMachine.items.get(vendingMachine.selectedProduct).price);
        vendingMachine.setVendingMachineState(new IdleState());
    }

    @Override
    public void returnFullMoney(VendingMachine vendingMachine) {
        //doNothing
    }
}

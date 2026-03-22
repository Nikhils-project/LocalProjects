package vendingMachine;

public class SelectProductState implements State{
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
        vendingMachine.refundTotalMoney();
        vendingMachine.setVendingMachineState(new IdleState());
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) {
        Items product = vendingMachine.items.get(codeNumber);
        if(product ==null || product.price >vendingMachine.sumOfCoin()){
            System.out.println("selected number is incorrect or less amount has been provided please collect the cash and try again");
            vendingMachine.refundTotalMoney();
            vendingMachine.setVendingMachineState(new IdleState());
            return;
        }
        vendingMachine.selectedProduct = codeNumber;
        vendingMachine.setVendingMachineState(new DisperseItemState());
    }

    @Override
    public void disperse(VendingMachine vendingMachine) {

    }

    @Override
    public void returnFullMoney(VendingMachine vendingMachine) {

    }
}

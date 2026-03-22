package vendingMachine;

public interface State {

    void clickOnInsertCoinButton(VendingMachine vendingMachine);
    void insertCoin(VendingMachine vendingMachine , Coin coin);
    void clickOnStartProductSelectionButton(VendingMachine vendingMachine);
    void clickOnCancelButton(VendingMachine vendingMachine);
    void chooseProduct(VendingMachine vendingMachine , int codeNumber);
    void disperse(VendingMachine vendingMachine);
    void returnFullMoney(VendingMachine vendingMachine);
}

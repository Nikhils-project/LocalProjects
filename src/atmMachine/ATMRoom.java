package atmMachine;

public class ATMRoom {

    public static void main(String[] args){
        ATMMachine atm = new ATMMachine();
        atm.initialize();
        System.out.println("Insert your card");
        State currentState = atm.getCurrentState();
        currentState.insertCard(atm);
        currentState = atm.getCurrentState();
        currentState.entrePin(atm,"12345");
        currentState = atm.getCurrentState();
        currentState.chooseOperation(atm);
        currentState = atm.getCurrentState();
        currentState.performTransaction(atm,TransactionType.CashWithdrawable,1600);
    }

}

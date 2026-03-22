package atmMachine;

import atmMachine.cashwithdraw.CashWithdraw;
import atmMachine.cashwithdraw.FiveHundredCash;
import atmMachine.cashwithdraw.HundredCash;
import atmMachine.cashwithdraw.TwoThousandCash;

public class TransactionState extends State{

    CashWithdraw cashWithdraw = new TwoThousandCash(new FiveHundredCash(new HundredCash(null)));

    @Override
    public void performTransaction(ATMMachine atmMachine, TransactionType type, int amount) {

        switch (type){
            case CashWithdrawable -> withdrawCash(atmMachine ,amount);
            case CheckBalance -> displayBalance();
        }

    }

    private void withdrawCash(ATMMachine atmMachine ,int amount){
        cashWithdraw.withDraw(atmMachine ,amount);
    }

    private void displayBalance(){
        //TODO
    }
}

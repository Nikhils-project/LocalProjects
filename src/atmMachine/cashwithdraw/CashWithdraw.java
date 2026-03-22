package atmMachine.cashwithdraw;

import atmMachine.ATMMachine;

public interface CashWithdraw {

    boolean withDraw(ATMMachine atmMachine, int amount);

}

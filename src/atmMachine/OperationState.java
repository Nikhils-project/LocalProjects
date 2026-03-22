package atmMachine;

public class OperationState extends State{

    @Override
    public void chooseOperation(ATMMachine atmMachine) {
        atmMachine.setCurrentState(new TransactionState());
    }
}

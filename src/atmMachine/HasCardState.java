package atmMachine;

public class HasCardState extends State{

    @Override
    public void entrePin(ATMMachine atmMachine, String pin) {
        if(atmMachine.card.validatePin(pin)){
            System.out.println("validation successful!! choose operation");
            atmMachine.setCurrentState(new OperationState());
        }
    }
}

package atmMachine;

public class IdleState extends State {

    @Override
    public void insertCard(ATMMachine atmMachine) {
        System.out.println("Entre pin");
        atmMachine.setCurrentState(new HasCardState());
    }
}

package atmMachine;

abstract class State {

    public void insertCard(ATMMachine atmMachine){System.out.println("Opps! Something went wrong");}
    public void entrePin(ATMMachine atmMachine, String pin){System.out.println("Opps! Something went wrong");}
    public void chooseOperation(ATMMachine atmMachine){System.out.println("Opps! Something went wrong");}
    public void performTransaction(ATMMachine atmMachine , TransactionType type, int amount){System.out.println("Opps! Something went wrong");}

}
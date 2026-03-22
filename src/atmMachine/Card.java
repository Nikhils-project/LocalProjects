package atmMachine;

public class Card {
    BankAccount account;
    String pin;

    Card(BankAccount acc){
        account = acc;
        pin="12345";
    }

    boolean validatePin(String enteredPin){
        return enteredPin.equals(pin);
    }

}

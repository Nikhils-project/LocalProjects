package atmMachine;

import atmMachine.cashwithdraw.NoteType;

import java.util.HashMap;

public class ATMMachine {

    private State state = new IdleState();
    User user;
    Card card;
    HashMap<NoteType, Integer> noteCount = new HashMap<>();


    public void setCurrentState (State currentState) {
        this.state = currentState;
    }
    public State getCurrentState(){
        return state;
    }

    void initialize(){
        BankAccount bankAccount = new BankAccount(12345, 3000);
        card = new Card(bankAccount);
        user = new User(card);
        noteCount.put(NoteType.TwoThousand ,1);
        noteCount.put(NoteType.FiveHundred,2);
        noteCount.put(NoteType.Hundred , 10);
    }

    public int getNumberOfNote(NoteType type){
        Integer val = noteCount.get(type);
        return val!=null?val:0;
    }

    public void updateNote(NoteType type , int count){
        noteCount.put(type, noteCount.get(type)-count);
    }


}

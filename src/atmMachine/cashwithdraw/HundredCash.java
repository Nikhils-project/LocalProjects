package atmMachine.cashwithdraw;

import atmMachine.ATMMachine;

public class HundredCash implements CashWithdraw{

    CashWithdraw nextMachine;

    public HundredCash(CashWithdraw next){
        nextMachine = next;
    }


    @Override
    public boolean withDraw(ATMMachine atmMachine , int amount) {
        int totalHundredNote = atmMachine.getNumberOfNote(NoteType.Hundred);

        int requireNote = amount/100;
        int amountLeft = amount%100;
        if(requireNote > totalHundredNote){
            amountLeft = amount - totalHundredNote *100;
            requireNote = totalHundredNote;
        }
        if(requireNote>0 && amountLeft==0){
            updateAmount(atmMachine , requireNote);
        }

        if(amountLeft !=0){
            System.out.println("Opps!! Something went wrong");
            return false;
        }

        return true;

    }

    private void updateAmount(ATMMachine atmMachine ,int requiredNote){
        if(requiredNote!=0){
            System.out.println("Number of Hundred note  "+requiredNote);
        }
        atmMachine.updateNote(NoteType.Hundred,requiredNote);
    }
}

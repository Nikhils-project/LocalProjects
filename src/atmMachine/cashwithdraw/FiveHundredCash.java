package atmMachine.cashwithdraw;

import atmMachine.ATMMachine;

public class FiveHundredCash implements CashWithdraw{

    CashWithdraw nextMachine;

    public FiveHundredCash(CashWithdraw next){
        nextMachine = next;
    }


    @Override
    public boolean withDraw(ATMMachine atmMachine , int amount) {
        int totalFiveHundredNote = atmMachine.getNumberOfNote(NoteType.FiveHundred);

        int requireNote = amount/500;
        int amountLeft = amount%500;
        if(requireNote > totalFiveHundredNote){
            amountLeft = amount - totalFiveHundredNote *500;
            requireNote = totalFiveHundredNote;
        }
        if(requireNote>0 && amountLeft==0){
            updateAmount(atmMachine,requireNote);
        }

        if(amountLeft !=0){
            if(nextMachine.withDraw(atmMachine,amountLeft)){
                updateAmount(atmMachine,requireNote);
            }else{
                return false;
            }
        }

        return true;
    }


    private void updateAmount(ATMMachine atmMachine ,int requiredNote){
        if(requiredNote!=0){
            System.out.println("Number Five Hundred note  "+requiredNote);
        }

        atmMachine.updateNote(NoteType.FiveHundred,requiredNote);
    }

}

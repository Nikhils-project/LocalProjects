package atmMachine.cashwithdraw;

import atmMachine.ATMMachine;

public class TwoThousandCash implements CashWithdraw{

    CashWithdraw nextMachine;

    public TwoThousandCash(CashWithdraw next){
        nextMachine = next;
    }


    @Override
    public boolean withDraw(ATMMachine atmMachine ,int amount) {
        int totalTwoThousandNote = atmMachine.getNumberOfNote(NoteType.TwoThousand);

        int requireNote = amount/2000;
        int amountLeft = amount%2000;
        if(requireNote > totalTwoThousandNote){
            amountLeft = amount - totalTwoThousandNote*2000;
            requireNote = totalTwoThousandNote;
        }
        if(requireNote>0 && amountLeft==0){
            updateAmount(atmMachine,requireNote);
        }

        if(amountLeft !=0){
            if(nextMachine.withDraw(atmMachine,amount)){
                updateAmount(atmMachine , requireNote);
            }else{
                return false;
            }
        }

        return true;
    }

    private void updateAmount(ATMMachine atmMachine ,int requiredNote){
        if(requiredNote!=0){
            System.out.println("Number of two thousands note  "+requiredNote);
        }
        atmMachine.updateNote(NoteType.TwoThousand,requiredNote);
    }
}

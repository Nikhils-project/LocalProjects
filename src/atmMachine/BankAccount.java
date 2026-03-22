package atmMachine;

public class BankAccount {

    int accountNumber;
    int totalBalance;

    BankAccount(int number, int cash){
        accountNumber = number;
        totalBalance = cash;
    }

    boolean updateAccountBalance(int amount , boolean isDeposit){

        if(isDeposit){
            totalBalance += amount;
            return true;
        }

        if(amount>totalBalance){
            return false;
        }else {
            totalBalance -= amount;
            return true;
        }
    }

    int getAvailableBalance(){
        return totalBalance;
    }

}

package ATM.states;

import ATM.models.ATMCard;
import ATM.models.Account;

public class TransactionState implements ATMState {
    private ATMContext atmContext;
    
    public TransactionState(ATMContext atmContext) {
        this.atmContext = atmContext;
    }
    
    @Override
    public void insertCard(ATMCard card) {
        System.out.println("Transaction in progress. Please complete current transaction.");
    }
    
    @Override
    public void enterPin(String pin) {
        System.out.println("Transaction in progress. Please complete current transaction.");
    }
    
    @Override
    public void selectTransaction(String transactionType) {
        System.out.println("Transaction in progress. Please complete current transaction.");
    }
    
    @Override
    public void enterAmount(double amount) {
        String transactionType = atmContext.getSelectedTransactionType();
        Account account = atmContext.getCurrentAccount();
        
        if (transactionType.equals("withdraw") || transactionType.equals("2")) {
            if (account.withdraw(amount)) {
                System.out.println("Please take your cash: $" + amount);
                System.out.println("Remaining balance: $" + account.getBalance());
                System.out.println("Transaction completed successfully.");
            } else {
                System.out.println("Insufficient funds or invalid amount.");
            }
        } 
        else if (transactionType.equals("deposit") || transactionType.equals("3")) {
            account.deposit(amount);
            System.out.println("Amount deposited: $" + amount);
            System.out.println("New balance: $" + account.getBalance());
            System.out.println("Transaction completed successfully.");
        }
        
        ejectCard();
    }
    
    @Override
    public void ejectCard() {
        System.out.println("Thank you for using our ATM. Card ejected.");
        atmContext.reset();
        atmContext.setState(new IdleState(atmContext));
    }
    
    @Override
    public void cancelTransaction() {
        System.out.println("Transaction cancelled. Ejecting card.");
        ejectCard();
    }
}
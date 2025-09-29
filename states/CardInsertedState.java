package ATM.states;

import ATM.models.ATMCard;
import ATM.models.Account;

public class CardInsertedState implements ATMState {
    private ATMContext atmContext;
    
    public CardInsertedState(ATMContext atmContext) {
        this.atmContext = atmContext;
    }
    
    @Override
    public void insertCard(ATMCard card) {
        System.out.println("Card already inserted. Please enter PIN.");
    }
    
    @Override
    public void enterPin(String pin) {
        ATMCard currentCard = atmContext.getCurrentCard();
        Account account = atmContext.getAccountByNumber(currentCard.getAccountNumber());
        
        if (account == null) {
            System.out.println("Account not found. Ejecting card.");
            ejectCard();
            return;
        }
        
        if (account.validatePin(pin)) {
            System.out.println("PIN validated successfully.");
            atmContext.setCurrentAccount(account);
            atmContext.resetWrongPinAttempts();
            atmContext.setState(new PinValidatedState(atmContext));
        } else {
            atmContext.incrementWrongPinAttempts();
            System.out.println("Incorrect PIN. Attempts: " + atmContext.getWrongPinAttempts());
            
            if (atmContext.getWrongPinAttempts() >= 3) {
                System.out.println("Too many wrong attempts. Card blocked.");
                currentCard.blockCard();
                ejectCard();
            } else {
                System.out.println("Please try again.");
            }
        }
    }
    
    @Override
    public void selectTransaction(String transactionType) {
        System.out.println("Please enter your PIN first.");
    }
    
    @Override
    public void enterAmount(double amount) {
        System.out.println("Please enter your PIN first.");
    }
    
    @Override
    public void ejectCard() {
        System.out.println("Card ejected.");
        atmContext.reset();
        atmContext.setState(new IdleState(atmContext));
    }
    
    @Override
    public void cancelTransaction() {
        System.out.println("Transaction cancelled. Ejecting card.");
        ejectCard();
    }
}
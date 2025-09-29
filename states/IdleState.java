package ATM.states;

import ATM.models.ATMCard;

public class IdleState implements ATMState {
    private ATMContext atmContext;
    
    public IdleState(ATMContext atmContext) {
        this.atmContext = atmContext;
    }
    
    @Override
    public void insertCard(ATMCard card) {
        if (card.isBlocked()) {
            System.out.println("Card is blocked. Please contact your bank.");
            return;
        }
        
        System.out.println("Card inserted. Please enter your PIN.");
        atmContext.setCurrentCard(card);
        atmContext.setState(new CardInsertedState(atmContext));
    }
    
    @Override
    public void enterPin(String pin) {
        System.out.println("Please insert your card first.");
    }
    
    @Override
    public void selectTransaction(String transactionType) {
        System.out.println("Please insert your card first.");
    }
    
    @Override
    public void enterAmount(double amount) {
        System.out.println("Please insert your card first.");
    }
    
    @Override
    public void ejectCard() {
        System.out.println("No card to eject.");
    }
    
    @Override
    public void cancelTransaction() {
        System.out.println("No transaction to cancel.");
    }
}
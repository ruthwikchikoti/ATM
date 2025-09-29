package ATM.states;

import ATM.models.*;
import java.util.HashMap;
import java.util.Map;

public class ATMContext {
    private ATMState currentState;
    private ATMCard currentCard;
    private Account currentAccount;
    private Map<String, Account> accountDatabase;
    private int wrongPinAttempts;
    private String selectedTransactionType;
    
    public ATMContext() {
        this.currentState = new IdleState(this);
        this.accountDatabase = new HashMap<>();
        this.wrongPinAttempts = 0;
        initializeAccounts();
    }
    
    private void initializeAccounts() {
        accountDatabase.put("1234567890", new Account("1234567890", "1234", 5000.0));
        accountDatabase.put("0987654321", new Account("0987654321", "4321", 3000.0));
    }
    
    public void setState(ATMState state) {
        this.currentState = state;
    }
    
    public void insertCard(ATMCard card) {
        currentState.insertCard(card);
    }
    
    public void enterPin(String pin) {
        currentState.enterPin(pin);
    }
    
    public void selectTransaction(String transactionType) {
        currentState.selectTransaction(transactionType);
    }
    
    public void enterAmount(double amount) {
        currentState.enterAmount(amount);
    }
    
    public void ejectCard() {
        currentState.ejectCard();
    }
    
    public void cancelTransaction() {
        currentState.cancelTransaction();
    }
    
    public void setCurrentCard(ATMCard card) {
        this.currentCard = card;
    }
    
    public ATMCard getCurrentCard() {
        return currentCard;
    }
    
    public void setCurrentAccount(Account account) {
        this.currentAccount = account;
    }
    
    public Account getCurrentAccount() {
        return currentAccount;
    }
    
    public Account getAccountByNumber(String accountNumber) {
        return accountDatabase.get(accountNumber);
    }
    
    public int getWrongPinAttempts() {
        return wrongPinAttempts;
    }
    
    public void incrementWrongPinAttempts() {
        this.wrongPinAttempts++;
    }
    
    public void resetWrongPinAttempts() {
        this.wrongPinAttempts = 0;
    }
    
    public String getSelectedTransactionType() {
        return selectedTransactionType;
    }
    
    public void setSelectedTransactionType(String transactionType) {
        this.selectedTransactionType = transactionType;
    }
    
    public void reset() {
        this.currentCard = null;
        this.currentAccount = null;
        this.wrongPinAttempts = 0;
        this.selectedTransactionType = null;
    }
    
    public String getCurrentStateName() {
        String className = currentState.getClass().getSimpleName();
        switch (className) {
            case "IdleState":
                return "Idle";
            case "CardInsertedState":
                return "Card Inserted";
            case "PinValidatedState":
                return "PIN Validated";
            case "TransactionState":
                return "Transaction";
            default:
                return "Unknown";
        }
    }
}
package ATM.models;

public class ATMCard {
    private String cardNumber;
    private String accountNumber;
    private boolean isBlocked;
    
    public ATMCard(String cardNumber, String accountNumber) {
        this.cardNumber = cardNumber;
        this.accountNumber = accountNumber;
        this.isBlocked = false;
    }
    
    public String getCardNumber() {
        return cardNumber;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public boolean isBlocked() {
        return isBlocked;
    }
    
    public void blockCard() {
        this.isBlocked = true;
    }
}
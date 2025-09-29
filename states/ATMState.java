package ATM.states;

import ATM.models.ATMCard;

public interface ATMState {
    void insertCard(ATMCard card);
    void enterPin(String pin);
    void selectTransaction(String transactionType);
    void enterAmount(double amount);
    void ejectCard();
    void cancelTransaction();
}
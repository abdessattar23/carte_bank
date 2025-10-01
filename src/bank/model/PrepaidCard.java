package bank.model;

import bank.model.enums.CardType;
import bank.model.enums.Status;

import java.time.LocalDate;

public class PrepaidCard extends Card {

    private double balance;

    public PrepaidCard(String number, LocalDate expirationDate, Status status, String clientId, double balance) {
        super(number, expirationDate, status, clientId);
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public CardType getCardType(){
        return CardType.PREPAID;
    }

    public boolean isOperationAllowed(double amount){
        if(amount <= balance){
            return true;
        }
        return false;
    }

}

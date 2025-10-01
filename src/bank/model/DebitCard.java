package bank.model;

import bank.model.enums.CardType;
import bank.model.enums.Status;

import java.time.LocalDate;

public class DebitCard extends Card {

    private double dailyLimit;

    public DebitCard(String number, LocalDate expirationDate, Status status, String clientId, double dailyLimit) {
        super(number, expirationDate, status, clientId);
        this.dailyLimit = dailyLimit;
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    public CardType getCardType(){
        return CardType.DEBIT;
    }

    public boolean isOperationAllowed(double amount){
        if(amount <= dailyLimit){
            return true;
        }
        return false;
    }
}

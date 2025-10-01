package bank.model;

import bank.model.enums.CardType;
import bank.model.enums.Status;

import java.time.LocalDate;

public class CreditCard extends Card {

    private double monthlyLimit;
    private double interestRate;

    public CreditCard(String number, LocalDate expirationDate, Status status, String clientId, double monthlyLimit, double interestRate) {
        super(number, expirationDate, status, clientId);
        this.interestRate = interestRate;
        this.monthlyLimit = monthlyLimit;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CardType getCardType(){
        return CardType.CREDIT;
    }

    public boolean isOperationAllowed(double amount){
        if(amount <= monthlyLimit){
            return true;
        }
        return false;
    }

}

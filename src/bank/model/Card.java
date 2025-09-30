package bank.model;

import bank.model.enums.CardType;
import bank.model.enums.Status;

import java.time.LocalDate;
import java.util.UUID;

public abstract class Card {

    private String id;
    private String number;
    private LocalDate expirationDate;
    private Status status;
    private String clientId;

    public Card(String number, LocalDate expirationDate, Status status, String clientId) {
        this.id = UUID.randomUUID().toString();
        this.number = number;
        this.expirationDate = expirationDate;
        this.status = status;
        this.clientId = clientId;
    }

    public String getId() {
        return id;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public String getNumber() {
        return number;
    }

    public Status getStatus() {
        return status;
    }

    public String getClientId() {
        return clientId;
    }

    public void activeCard() {
        this.status = Status.ACTIVE;
    }

    public void blockCard() {
        this.status = Status.BLOCKED;
    }

    public void suspendCard() {
        this.status = Status.SUSPENDED;
    }

    public abstract CardType getCardType();

    public abstract boolean isOperationAllowed(double amount);

    public String toString() {
        return "Card information: id= " + id + " | number= " + number + " | Card type: " + getCardType() + " | expirationDate= " + expirationDate + " | status= " + status + " | clientId= " + clientId;
    }
}

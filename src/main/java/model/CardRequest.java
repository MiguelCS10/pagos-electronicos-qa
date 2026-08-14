package model;

public class CardRequest {

    private int userId;
    private String cardNumber;
    private String cardHolder;
    private String expirationDate;
    private String cvv;

    public CardRequest() {
    }

    public CardRequest(int userId, String cardNumber, String cardHolder, String expirationDate, String cvv) {
        this.userId = userId;
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
    }

    public int getUserId() {
        return userId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public String getCvv() {
        return cvv;
    }
}

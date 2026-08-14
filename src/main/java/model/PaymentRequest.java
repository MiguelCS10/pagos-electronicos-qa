package model;

import java.math.BigDecimal;

public class PaymentRequest {

    private int userId;
    private int cardId;
    private BigDecimal amount;
    private String currency;

    public PaymentRequest() {
    }

    public PaymentRequest(int userId, int cardId, BigDecimal amount, String currency) {
        this.userId = userId;
        this.cardId = cardId;
        this.amount = amount;
        this.currency = currency;
    }

    public int getUserId() {
        return userId;
    }

    public int getCardId() {
        return cardId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
}

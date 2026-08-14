package model;

import java.math.BigDecimal;

public class PaymentResponse {

    private String transactionId;
    private String status;
    private int userId;
    private int cardId;
    private BigDecimal amount;
    private String currency;
    private String message;

    public PaymentResponse() {
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus() {
        return status;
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

    public String getMessage() {
        return message;
    }
}

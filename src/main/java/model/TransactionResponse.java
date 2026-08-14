package model;

public class TransactionResponse {

    private String transactionId;
    private String status;
    private String details;

    public TransactionResponse() {
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus() {
        return status;
    }

    public String getDetails() {
        return details;
    }
}

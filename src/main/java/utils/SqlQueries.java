package utils;

public final class SqlQueries {

    public static final String FIND_PAYMENT_BY_USER_AND_CARD = """
            SELECT
                userId,
                cardId,
                amount,
                currency,
                paymentDate
            FROM PAYMENTS
            WHERE userId = :userId
              AND cardId = :cardId
            ORDER BY paymentDate DESC
            """;

    public static final String FIND_TRANSACTION_HISTORY_BY_ID = """
            SELECT
                transactionId,
                status,
                details
            FROM TRANSACTION_HISTORY
            WHERE transactionId = :transactionId
            """;

    private SqlQueries() {
    }
}

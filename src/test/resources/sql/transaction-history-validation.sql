-- TODO_REQUIRES_REAL_ORACLE: consulta representativa para validar historial de transacciones.
SELECT
    transactionId,
    status,
    details
FROM TRANSACTION_HISTORY
WHERE transactionId = :transactionId;

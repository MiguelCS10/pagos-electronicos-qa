-- TODO_REQUIRES_REAL_ORACLE: consulta representativa para validar persistencia de pagos.
SELECT
    userId,
    cardId,
    amount,
    currency,
    paymentDate
FROM PAYMENTS
WHERE userId = :userId
  AND cardId = :cardId
ORDER BY paymentDate DESC;

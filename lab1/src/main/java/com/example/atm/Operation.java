package com.example.atm;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Operation {
    private final LocalDateTime timestamp;
    private final OperationType type;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;

    /**
     * @param timestamp     the time when the operation was performed
     * @param type          the type of the operation (CREATE, DEPOSIT, WITHDRAW)
     * @param amount        the amount involved in the operation
     * @param balanceAfter  the balance of the account after the operation
     */

    public Operation(LocalDateTime timestamp, OperationType type, BigDecimal amount, BigDecimal balanceAfter) {
        this.timestamp = timestamp;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public OperationType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    @Override
    public String toString() {
        return "Operation{" +
                "timestamp=" + timestamp +
                ", type=" + type +
                ", amount=" + amount +
                ", balanceAfter=" + balanceAfter +
                '}';
    }
}

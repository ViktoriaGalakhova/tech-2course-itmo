package com.example.atm;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class BankAccount {
    private final String accountId;
    private BigDecimal balance;
    private final List<Operation> operations;

    /**
     * @param accountId unique identifier of the account
     */
    public BankAccount(String accountId) {
        this.accountId = accountId;
        this.balance = BigDecimal.ZERO;
        this.operations = new ArrayList<>();
        // Записываем операцию создания счета
        operations.add(new Operation(LocalDateTime.now(), OperationType.CREATE, BigDecimal.ZERO, balance));
    }

    /**
     * @return the current balance
     */
    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * @param amount the amount to deposit
     * @throws InvalidAmountException if the amount is null or less than or equal to zero
     */
    public void deposit(BigDecimal amount) throws InvalidAmountException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be a positive value");
        }
        balance = balance.add(amount);
        operations.add(new Operation(LocalDateTime.now(), OperationType.DEPOSIT, amount, balance));
    }

    /**
     * @param amount the amount to withdraw
     * @throws InvalidAmountException if the amount is null or less than or equal to zero
     * @throws InsufficientFundsException if the balance is insufficient for the withdrawal
     */
    public void withdraw(BigDecimal amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be a positive value");
        }
        if (balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds in the account");
        }
        balance = balance.subtract(amount);
        operations.add(new Operation(LocalDateTime.now(), OperationType.WITHDRAW, amount, balance));
    }

    /**
     * @return list of operations
     */
    public List<Operation> getOperations() {
        return new ArrayList<>(operations);
    }

    /**
     * @return account ID
     */
    public String getAccountId() {
        return accountId;
    }
}

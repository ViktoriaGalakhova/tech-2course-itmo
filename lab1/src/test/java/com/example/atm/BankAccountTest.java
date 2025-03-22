package com.example.atm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    public void setUp() {
        account = new BankAccount("test-account");
    }

    @Test
    public void testInitialBalance() {
        assertEquals(BigDecimal.ZERO, account.getBalance(), "The initial balance should be 0.");
    }

    @Test
    public void testDeposit() throws InvalidAmountException {
        BigDecimal amount = new BigDecimal("100.50");
        account.deposit(amount);
        assertEquals(new BigDecimal("100.50"), account.getBalance(), "Balance should increase by the deposited amount.");
    }

    @Test
    public void testWithdraw() throws InvalidAmountException, InsufficientFundsException {
        account.deposit(new BigDecimal("200.00"));
        account.withdraw(new BigDecimal("50.00"));
        assertEquals(new BigDecimal("150.00"), account.getBalance(), "Balance should decrease by the withdrawn amount.");
    }


    @Test
    public void testOperationHistory() throws InvalidAmountException, InsufficientFundsException {
        account.deposit(new BigDecimal("100.00"));
        account.withdraw(new BigDecimal("50.00"));
        List<Operation> history = account.getOperations();
        // История должна содержать операции: создание, пополнение, снятие
        assertEquals(3, history.size(), "Operation history should contain 3 entries.");
    }
}

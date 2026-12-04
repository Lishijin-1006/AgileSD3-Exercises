package ie.tus.tdd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    void testInitialBalanceIsZero() {
        assertEquals(0, new BankAccount().getBalance());
    }

    @Test
    void testDepositIncreasesBalance() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void testNegativeDepositIsRejected() {
        BankAccount account = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50));
    }

    @Test
    void testZeroDepositIsRejected() {
        BankAccount account = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }
    @Test
    void testWithdrawalReducesBalance() {
        BankAccount account = new BankAccount();
        account.deposit(200);
        account.withdraw(75);
        assertEquals(125, account.getBalance());
    }

    @Test
    void testOverdraftIsRejected() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(150));
        assertEquals(100, account.getBalance());
    }

    @Test
    void testZeroOrNegativeWithdrawalIsRejected() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-10));
    }

    @Test
    void testWithdrawExactBalance() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        account.withdraw(100);
        assertEquals(0, account.getBalance());
    }
}
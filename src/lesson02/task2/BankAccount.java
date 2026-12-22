package lesson02.task2;

public class BankAccount {
    private final String number;
    private final String owner;
    private double balance;

    public BankAccount(String number, String owner, double balance) {
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть больше нуля");
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть больше нуля");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Недостаточно средств: нужно " + amount + ", есть " + balance);
        }
        balance -= amount;
    }

    public void transfer(BankAccount to, double amount) throws InsufficientFundsException {
        withdraw(amount);
        to.deposit(amount);
    }

    public double getBalance() {
        return balance;
    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return "Счёт " + number + " (" + owner + "): " + balance;
    }
}

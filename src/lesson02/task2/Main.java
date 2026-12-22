package lesson02.task2;

public class Main {
    public static void main(String[] args) {
        BankAccount first = new BankAccount("001", "Иван", 1000);
        BankAccount second = new BankAccount("002", "Мария", 500);

        first.deposit(300);
        System.out.println("Пополнение счёта 001 на 300: " + first);

        try {
            first.withdraw(100);
            System.out.println("Снятие со счёта 001 100: " + first);

            first.transfer(second, 400);
            System.out.println("Успешный перевод 400 со 001 на 002:");
            System.out.println(first);
            System.out.println(second);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка операции: " + e.getMessage());
        }

        try {
            first.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения: " + e.getMessage());
        }

        try {
            first.withdraw(2000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка снятия: " + e.getMessage());
        }

        try {
            first.transfer(second, 1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }

        System.out.println("Итоговые балансы:");
        System.out.println(first);
        System.out.println(second);
    }
}

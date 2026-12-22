package lesson03.task2;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = readDouble(sc, "Введите первое число: ");
        double b = readDouble(sc, "Введите второе число: ");
        System.out.println("Сумма: " + (a + b));
        System.out.println("Разница: " + (a - b));
        System.out.println("Произведение: " + (a * b));
    }
    static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.next().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод. Попробуйте снова.");
            }
        }
    }
}

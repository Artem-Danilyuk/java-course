package lesson03.task5;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = readSixDigit(sc, "Введите шестизначное число: ");
        int abs = Math.abs(n);
        int sumFirst = abs / 100000 % 10 + abs / 10000 % 10 + abs / 1000 % 10;
        int sumLast = abs / 100 % 10 + abs / 10 % 10 + abs % 10;
        System.out.println(sumFirst == sumLast ? "Счастливое число" : "Несчастливое число");
    }
    static int readSixDigit(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            int n = Integer.parseInt(sc.next());
            if (Math.abs(n) >= 100000 && Math.abs(n) <= 999999) {
                return n;
            }
            System.out.println("Ошибка: нужно ввести шестизначное число. Попробуйте снова.");
        }
    }
}

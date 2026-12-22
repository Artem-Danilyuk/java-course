package lesson03.task3;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = readFourDigit(sc, "Введите четырёхзначное число: ");
        int sign = n < 0 ? -1 : 1;
        int abs = Math.abs(n);
        int reversed = 0;
        while (abs > 0) {
            reversed = reversed * 10 + abs % 10;
            abs /= 10;
        }
        System.out.println("Результат: " + reversed * sign);
    }
    static int readFourDigit(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            int n = Integer.parseInt(sc.next());
            if (Math.abs(n) >= 1000 && Math.abs(n) <= 9999) {
                return n;
            }
            System.out.println("Ошибка: нужно ввести четырёхзначное число. Попробуйте снова.");
        }
    }
}

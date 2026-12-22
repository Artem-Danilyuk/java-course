package lesson01.task2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String number;
        while (true) {
            System.out.println("Введите шестизначное число:");
            number = scanner.next();
            if (number.length() == 6) {
                break;
            }
            System.out.println("Нужно ровно 6 цифр, попробуйте снова.");
        }

        int left = digit(number, 0) + digit(number, 1) + digit(number, 2);
        int right = digit(number, 3) + digit(number, 4) + digit(number, 5);

        System.out.println(left == right ? "Да" : "Нет");
    }

    static int digit(String s, int i) {
        return s.charAt(i) - '0';
    }
}

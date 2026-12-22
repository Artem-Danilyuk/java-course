package lesson03.task8;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите начало диапазона: ");
        int from = sc.nextInt();
        System.out.print("Введите конец диапазона: ");
        int to = sc.nextInt();
        if (from > to) {
            int tmp = from;
            from = to;
            to = tmp;
        }
        System.out.println("Простые числа:");
        for (int n = Math.max(2, from); n <= to; n++) {
            if (isPrime(n)) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d <= n / d; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }
}

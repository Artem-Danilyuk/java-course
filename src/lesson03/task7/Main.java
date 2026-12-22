package lesson03.task7;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите неотрицательное число (не больше 20): ");
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Ошибка: число должно быть от 0 до 20.");
            return;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        System.out.println(n + "! = " + result);
    }
}

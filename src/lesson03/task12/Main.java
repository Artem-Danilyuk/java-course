package lesson03.task12;

import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество элементов: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Ошибка: количество элементов должно быть положительным.");
            return;
        }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        System.out.println("Исходный массив: " + Arrays.toString(a));
        System.out.println("Факториалы: " + Arrays.toString(factorials(a)));
    }
    static long[] factorials(int[] a) {
        long[] result = new long[a.length];
        for (int i = 0; i < a.length; i++) {
            long fact = 1;
            for (int k = 2; k <= a[i]; k++) {
                fact *= k;
            }
            result[i] = fact;
        }
        return result;
    }
}

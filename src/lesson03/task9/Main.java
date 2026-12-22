package lesson03.task9;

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
        int sum = 0;
        for (int x : a) {
            sum += x;
        }
        System.out.println("Элементы массива: " + Arrays.toString(a));
        System.out.println("Сумма: " + sum);
        System.out.println("Среднее арифметическое: " + (double) sum / n);
    }
}

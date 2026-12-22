package lesson03.task10;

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
        System.out.print("Введите искомое число: ");
        int target = sc.nextInt();
        int count = 0;
        for (int x : a) {
            if (x == target) {
                count++;
            }
        }
        System.out.println("Массив: " + Arrays.toString(a));
        System.out.println("Число " + target + " встречается " + count + " раз(а)");
    }
}

package lesson03.task19;

import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество элементов: ");
        int n = sc.nextInt();
        Integer[] a = new Integer[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        System.out.println("Массив: " + Arrays.toString(a));
        System.out.println("Среднее арифметическое: " + average(a));
    }
    static <T extends Number> double average(T[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        double sum = 0;
        for (T value : array) {
            sum += value.doubleValue();
        }
        return sum / array.length;
    }
}

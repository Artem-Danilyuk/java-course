package lesson03.task21;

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
        System.out.println("Минимум: " + min(a));
    }
    static <T extends Comparable<? super T>> T min(T[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        T min = array[0];
        for (T value : array) {
            if (value.compareTo(min) < 0) {
                min = value;
            }
        }
        return min;
    }
}

package lesson03.task23;

import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество элементов отсортированного массива: ");
        int n = sc.nextInt();
        Integer[] a = new Integer[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        System.out.print("Введите искомое значение: ");
        Integer key = sc.nextInt();
        int index = binarySearch(a, key);
        System.out.println("Массив: " + Arrays.toString(a));
        System.out.println(index >= 0 ? "Индекс: " + index : "Не найдено");
    }
    static <T extends Comparable<? super T>> int binarySearch(T[] array, T key) {
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = array[mid].compareTo(key);
            if (cmp == 0) {
                return mid;
            }
            if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}

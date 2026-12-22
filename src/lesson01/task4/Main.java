package lesson01.task4;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] a = new int[10];
        Random random = new Random();

        for (int i = 0; i < a.length; i++) {
            a[i] = random.nextInt(21) - 10;
        }
        System.out.println("Массив: " + Arrays.toString(a));

        int sum = 0;
        for (int x : a) {
            sum += x;
        }
        double average = (double) sum / a.length;
        System.out.println("Среднее: " + average);

        int count = 0;
        for (int x : a) {
            if (x < average) {
                count++;
            }
        }
        int[] smaller = new int[count];
        int j = 0;
        for (int x : a) {
            if (x < average) {
                smaller[j++] = x;
            }
        }
        System.out.println("Меньше среднего: " + Arrays.toString(smaller));

        Arrays.sort(a);
        System.out.println("Отсортированный: " + Arrays.toString(a));
    }
}

package lesson03.task18;

import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double[] values = new Double[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            values[i] = Double.parseDouble(sc.next().replace(',', '.'));
        }
        System.out.println("Минимум: " + min5(values[0], values[1], values[2], values[3], values[4]));
    }
    static <T extends Comparable<? super T>> T min5(T a, T b, T c, T d, T e) {
        T min = a;
        for (T value : Arrays.asList(b, c, d, e)) {
            if (value.compareTo(min) < 0) {
                min = value;
            }
        }
        return min;
    }
}

package lesson01.task5;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите количество строк:");
        int rows = scanner.nextInt();
        System.out.println("Введите количество столбцов:");
        int cols = scanner.nextInt();

        int[][] a = create(rows, cols);
        System.out.println("Исходный массив:");
        print(a);

        System.out.println("Введите номер удаляемой строки (от 1 до " + rows + "):");
        int number = scanner.nextInt();
        if (number < 1 || number > rows) {
            System.out.println("Неверный номер строки, удаление отменено.");
            print(a);
            return;
        }
        int[][] b = deleteRow(a, number - 1);
        System.out.println("После удаления:");
        print(b);
    }

    static int[][] create(int rows, int cols) {
        int[][] a = new int[rows][cols];
        Random random = new Random();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = random.nextInt(11);
            }
        }
        return a;
    }

    static void print(int[][] a) {
        for (int[] row : a) {
            System.out.println(Arrays.toString(row));
        }
    }

    static int[][] deleteRow(int[][] a, int index) {
        int[][] b = new int[a.length - 1][a[0].length];
        for (int i = 0, k = 0; i < a.length; i++) {
            if (i == index) {
                continue;
            }
            b[k++] = a[i];
        }
        return b;
    }
}

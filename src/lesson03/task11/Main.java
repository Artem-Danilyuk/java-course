package lesson03.task11;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите левую границу: ");
        int from = sc.nextInt();
        System.out.print("Введите правую границу: ");
        int to = sc.nextInt();
        System.out.println("Сумма чисел от " + from + " до " + to + ": " + sumInRange(from, to));
    }
    static int sumInRange(int from, int to) {
        if (from > to) {
            int tmp = from;
            from = to;
            to = tmp;
        }
        int sum = 0;
        for (int i = from; i <= to; i++) {
            sum += i;
        }
        return sum;
    }
}

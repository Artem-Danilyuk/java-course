package lesson03.task6;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = readInt(sc, "Введите число от 1 до 100: ", 1, 100);
        if (n % 3 == 0 && n % 5 == 0) {
            System.out.println("Fizz Buzz");
        } else if (n % 3 == 0) {
            System.out.println("Fizz");
        } else if (n % 5 == 0) {
            System.out.println("Buzz");
        } else {
            System.out.println(n);
        }
    }
    static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            int n = Integer.parseInt(sc.next());
            if (n >= min && n <= max) {
                return n;
            }
            System.out.println("Ошибка: введите значение от " + min + " до " + max + ". Попробуйте снова.");
        }
    }
}

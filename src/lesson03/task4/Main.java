package lesson03.task4;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = readInt(sc, "Введите количество часов (0-23): ", 0, 23);
        if (hour < 6) {
            System.out.println("Good Night");
        } else if (hour < 13) {
            System.out.println("Good Morning");
        } else if (hour < 17) {
            System.out.println("Good Day");
        } else {
            System.out.println("Good Evening");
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

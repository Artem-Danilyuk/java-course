package lesson01.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество ярусов:");
        int tiers = scanner.nextInt();
        System.out.println("Введите высоту первого (верхнего) яруса:");
        int firstHeight = scanner.nextInt();

        int maxStars = 0;
        for (int t = 0; t < tiers; t++) {
            int height = firstHeight + t;
            int topStars = 2 * t + 1;
            maxStars = Math.max(maxStars, topStars + 2 * (height - 1));
        }

        for (int t = 0; t < tiers; t++) {
            int height = firstHeight + t;
            int topStars = 2 * t + 1;
            for (int row = 0; row < height; row++) {
                int stars = topStars + 2 * row;
                int spaces = (maxStars - stars) / 2;
                System.out.println(" ".repeat(spaces) + "*".repeat(stars));
            }
        }

        int trunkSpaces = maxStars / 2;
        for (int i = 0; i < Math.max(1, firstHeight / 2); i++) {
            System.out.println(" ".repeat(trunkSpaces) + "*");
        }
    }
}

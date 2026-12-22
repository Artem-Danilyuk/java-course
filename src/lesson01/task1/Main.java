package lesson01.task1;

import java.util.Scanner;

public class Main {
    static final String[] MONTHS = {
            "января", "февраля", "марта", "апреля", "мая", "июня",
            "июля", "августа", "сентября", "октября", "ноября", "декабря"
    };

    static final String[] ANIMALS = {
            "крысы", "быка", "тигра", "кролика", "дракона", "змеи",
            "лошади", "козы", "обезьяны", "петуха", "собаки", "свиньи"
    };

    static final String[] SIGNS = {
            "козерог", "водолей", "рыбы", "овен", "телец", "близнецы",
            "рак", "лев", "дева", "весы", "скорпион", "стрелец", "козерог"
    };

    static final int[] BOUNDARY_DAY = {19, 18, 20, 19, 20, 20, 22, 22, 22, 22, 21, 21};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите дату рождения (например: 5 декабря 1974 г):");

        int day = scanner.nextInt();
        String monthName = scanner.next().toLowerCase();
        int year = scanner.nextInt();

        int month = monthNumber(monthName);
        if (month == 0) {
            System.out.println("Неизвестный месяц");
            return;
        }

        System.out.println("Знак: " + signOf(day, month) + " Год: " + animalOf(year));
    }

    static int monthNumber(String name) {
        for (int i = 0; i < MONTHS.length; i++) {
            if (MONTHS[i].equals(name)) {
                return i + 1;
            }
        }
        return 0;
    }

    static String signOf(int day, int month) {
        int index = month - 1;
        if (day > BOUNDARY_DAY[index]) {
            index++;
        }
        return SIGNS[index];
    }

    static String animalOf(int year) {
        return ANIMALS[Math.floorMod(year - 4, 12)];
    }
}

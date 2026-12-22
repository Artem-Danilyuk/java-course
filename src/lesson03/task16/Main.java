package lesson03.task16;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction a = new Fraction();
        Fraction b = new Fraction();
        System.out.println("Первая дробь:");
        a.input(sc);
        System.out.println("Вторая дробь:");
        b.input(sc);
        a.print();
        b.print();
        System.out.println("a + b = " + a.add(b));
        System.out.println("a - b = " + a.subtract(b));
        System.out.println("a * b = " + a.multiply(b));
        System.out.println("a / b = " + a.divide(b));
    }
}

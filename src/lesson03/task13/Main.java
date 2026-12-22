package lesson03.task13;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person person = new Person();
        person.input(sc);
        person.print();
        System.out.println("Город (через геттер): " + person.getCity());
    }
}

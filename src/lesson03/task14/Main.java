package lesson03.task14;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        City city = new City();
        city.input(sc);
        city.print();
        System.out.println("Население (через геттер): " + city.getPopulation());
    }
}

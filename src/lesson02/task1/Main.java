package lesson02.task1;

public class Main {
    public static void main(String[] args) {
        Point a = new Point();
        Point b = new Point(3, 4);
        Point c = new Point(3, 4);

        System.out.println("A: " + a);
        System.out.println("B: " + b);
        System.out.println("Расстояние A-B: " + a.distanceTo(b));
        System.out.println("B.equals(C): " + b.equals(c));
        System.out.println("Количество точек: " + Point.getCount());
    }
}

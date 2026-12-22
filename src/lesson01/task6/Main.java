package lesson01.task6;

public class Main {
    public static void main(String[] args) {
        for (int n = 0; n <= 10_000_000; n++) {
            String s = "" + n;
            int power = s.length();
            int sum = 0;

            for (int i = 0; i < power; i++) {
                int d = s.charAt(i) - '0';
                sum += (int) Math.pow(d, power);
            }

            if (sum == n) {
                System.out.println(n);
            }
        }
    }
}

package lesson03.task16;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class Fraction  {
    private int numerator;
    private int denominator;
    public Fraction()  {
        this.numerator = 0;
        this.denominator = 1;
    }
    public Fraction(int numerator, int denominator)  {
        if (denominator == 0)  {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        this.numerator = numerator;
        this.denominator = denominator;
        normalize();
    }
    public void input(Scanner sc)  {
        this.numerator = readInt(sc, "Числитель: ");
        while (true)  {
            this.denominator = readInt(sc, "Знаменатель: ");
            if (this.denominator != 0)  {
                break;
            }
            System.out.println("Ошибка: знаменатель не может быть равен нулю. Попробуйте снова.");
        }
        normalize();
    }
    public void print()  {
        System.out.println(this);
    }
    public int getNumerator()  {
        return numerator;
    }
    public void setNumerator(int numerator)  {
        this.numerator = numerator;
        normalize();
    }
    public int getDenominator()  {
        return denominator;
    }
    public void setDenominator(int denominator)  {
        if (denominator == 0)  {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        this.denominator = denominator;
        normalize();
    }
    public Fraction add(Fraction other)  {
        int num = this.numerator * other.denominator + other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }
    public Fraction subtract(Fraction other)  {
        int num = this.numerator * other.denominator - other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }
    public Fraction multiply(Fraction other)  {
        return new Fraction(this.numerator * other.numerator, this.denominator * other.denominator);
    }
    public Fraction divide(Fraction other)  {
        if (other.numerator == 0)  {
            throw new IllegalArgumentException("Деление на ноль");
        }
        return new Fraction(this.numerator * other.denominator, this.denominator * other.numerator);
    }
    private void normalize()  {
        if (denominator < 0)  {
            numerator = -numerator;
            denominator = -denominator;
        }
        int g = gcd(Math.abs(numerator), Math.abs(denominator));
        if (g != 0)  {
            numerator /= g;
            denominator /= g;
        }
    }
    private static int gcd(int a, int b)  {
        while (b != 0)  {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
    private static int readInt(Scanner sc, String prompt)  {
        while (true)  {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try  {
                return Integer.parseInt(line);
            }
            catch (NumberFormatException e)  {
                System.out.println("Некорректный ввод. Попробуйте снова.");
            }
        }
    }
    @Override public String toString()  {
        if (denominator == 1)  {
            return String.valueOf(numerator);
        }
        return numerator + "/" + denominator;
    }
}

package lesson03.task14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class City  {
    private String name;
    private String region;
    private String country;
    private int population;
    private String postalCode;
    private String phoneCode;
    public City()  {

    }
    public City(String name, String region, String country, int population, String postalCode, String phoneCode)  {
        this.name = name;
        this.region = region;
        this.country = country;
        this.population = population;
        this.postalCode = postalCode;
        this.phoneCode = phoneCode;
    }
    public void input(Scanner sc)  {
        System.out.print("Название города: ");
        this.name = sc.nextLine();
        System.out.print("Название региона: ");
        this.region = sc.nextLine();
        System.out.print("Название страны: ");
        this.country = sc.nextLine();
        this.population = readInt(sc, "Количество жителей в городе: ");
        System.out.print("Почтовый индекс города: ");
        this.postalCode = sc.nextLine();
        System.out.print("Телефонный код города: ");
        this.phoneCode = sc.nextLine();
    }
    public void print()  {
        System.out.println("Название города: " + name);
        System.out.println("Название региона: " + region);
        System.out.println("Название страны: " + country);
        System.out.println("Количество жителей: " + population);
        System.out.println("Почтовый индекс: " + postalCode);
        System.out.println("Телефонный код: " + phoneCode);
    }
    public String getName()  {
        return name;
    }
    public void setName(String name)  {
        this.name = name;
    }
    public String getRegion()  {
        return region;
    }
    public void setRegion(String region)  {
        this.region = region;
    }
    public String getCountry()  {
        return country;
    }
    public void setCountry(String country)  {
        this.country = country;
    }
    public int getPopulation()  {
        return population;
    }
    public void setPopulation(int population)  {
        this.population = population;
    }
    public String getPostalCode()  {
        return postalCode;
    }
    public void setPostalCode(String postalCode)  {
        this.postalCode = postalCode;
    }
    public String getPhoneCode()  {
        return phoneCode;
    }
    public void setPhoneCode(String phoneCode)  {
        this.phoneCode = phoneCode;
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
}

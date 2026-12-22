package lesson03.task15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class Country  {
    private String name;
    private String continent;
    private long population;
    private String phoneCode;
    private String capital;
    private List<String> cities;
    public Country()  {
        this.cities = new ArrayList<>();
    }
    public Country(String name, String continent, long population, String phoneCode, String capital, List<String> cities)  {
        this.name = name;
        this.continent = continent;
        this.population = population;
        this.phoneCode = phoneCode;
        this.capital = capital;
        this.cities = new ArrayList<>(cities);
    }
    public void input(Scanner sc)  {
        System.out.print("Название страны: ");
        this.name = sc.nextLine();
        System.out.print("Название континента: ");
        this.continent = sc.nextLine();
        this.population = readLong(sc, "Количество жителей в стране: ");
        System.out.print("Телефонный код страны: ");
        this.phoneCode = sc.nextLine();
        System.out.print("Название столицы: ");
        this.capital = sc.nextLine();
        System.out.print("Названия городов страны (через запятую): ");
        String line = sc.nextLine();
        this.cities = new ArrayList<>();
        if (!line.trim().isEmpty())  {
            for (String part : line.split(","))  {
                String city = part.trim();
                if (!city.isEmpty())  {
                    this.cities.add(city);
                }
            }
        }
    }
    public void print()  {
        System.out.println("Название страны: " + name);
        System.out.println("Континент: " + continent);
        System.out.println("Количество жителей: " + population);
        System.out.println("Телефонный код страны: " + phoneCode);
        System.out.println("Столица: " + capital);
        System.out.println("Города страны: " + String.join(", ", cities));
    }
    public String getName()  {
        return name;
    }
    public void setName(String name)  {
        this.name = name;
    }
    public String getContinent()  {
        return continent;
    }
    public void setContinent(String continent)  {
        this.continent = continent;
    }
    public long getPopulation()  {
        return population;
    }
    public void setPopulation(long population)  {
        this.population = population;
    }
    public String getPhoneCode()  {
        return phoneCode;
    }
    public void setPhoneCode(String phoneCode)  {
        this.phoneCode = phoneCode;
    }
    public String getCapital()  {
        return capital;
    }
    public void setCapital(String capital)  {
        this.capital = capital;
    }
    public List<String> getCities()  {
        return new ArrayList<>(cities);
    }
    public void setCities(List<String> cities)  {
        this.cities = new ArrayList<>(cities);
    }
    private static long readLong(Scanner sc, String prompt)  {
        while (true)  {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try  {
                return Long.parseLong(line);
            }
            catch (NumberFormatException e)  {
                System.out.println("Некорректный ввод. Попробуйте снова.");
            }
        }
    }
}

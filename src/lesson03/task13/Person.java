package lesson03.task13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class Person  {
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;
    public Person()  {

    }
    public Person(String fullName, String birthDate, String phone, String city, String country, String address)  {
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.city = city;
        this.country = country;
        this.address = address;
    }
    public void input(Scanner sc)  {
        System.out.print("ФИО: ");
        this.fullName = sc.nextLine();
        System.out.print("Дата рождения: ");
        this.birthDate = sc.nextLine();
        System.out.print("Контактный телефон: ");
        this.phone = sc.nextLine();
        System.out.print("Город: ");
        this.city = sc.nextLine();
        System.out.print("Страна: ");
        this.country = sc.nextLine();
        System.out.print("Домашний адрес: ");
        this.address = sc.nextLine();
    }
    public void print()  {
        System.out.println("ФИО: " + fullName);
        System.out.println("Дата рождения: " + birthDate);
        System.out.println("Контактный телефон: " + phone);
        System.out.println("Город: " + city);
        System.out.println("Страна: " + country);
        System.out.println("Домашний адрес: " + address);
    }
    public String getFullName()  {
        return fullName;
    }
    public void setFullName(String fullName)  {
        this.fullName = fullName;
    }
    public String getBirthDate()  {
        return birthDate;
    }
    public void setBirthDate(String birthDate)  {
        this.birthDate = birthDate;
    }
    public String getPhone()  {
        return phone;
    }
    public void setPhone(String phone)  {
        this.phone = phone;
    }
    public String getCity()  {
        return city;
    }
    public void setCity(String city)  {
        this.city = city;
    }
    public String getCountry()  {
        return country;
    }
    public void setCountry(String country)  {
        this.country = country;
    }
    public String getAddress()  {
        return address;
    }
    public void setAddress(String address)  {
        this.address = address;
    }
}

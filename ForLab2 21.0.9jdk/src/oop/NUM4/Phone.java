package oop.NUM4;

import java.io.*;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;
import java.util.SimpleTimeZone;

public class Phone {
    private int id;
    private String name; //имя
    private String surname; // отчество
    private String secondName;  //  фамилия
    private String address;  // адрес
    private int townTime; // время в городе
    private int outTownTime; // время вне города
    private double balance; //баланс

    //конструктор
    public Phone(int id, String secondName, String name, String surname, String address , double balance, int townTime, int outTownTime){
        this.id = id;
        this.secondName = secondName;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.balance = balance;
        this.townTime = townTime;
        this.outTownTime = outTownTime;
    }

    //гетеры
    public int getId() {
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public String getSurname(){
        return this.surname;
    }
    public String getSecondName(){
        return this.secondName;
    }
    public String getAddress(){
        return this.address;
    }
    public int getTownTime(){
        return this.townTime;
    }
    public double getBalance(){
        return this.balance;
    }
    public int  getOutTownTime(){
        return this.outTownTime;
    }
    //

    //сетеры
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSurname(String surname){
        this.surname  = surname;
    }
    public void setSecondName(String secondName){
        this.secondName = secondName;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setTownTime(int townTime){
        this.townTime = townTime;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public void setOutTownTime(int outTownTime) {
        this.outTownTime = outTownTime;
    }
    //

    //методы для оформления таблицы
    public  String toString() {
        return String.format("| %-3d | %-12s | %-10s | %-20s | %-35s | %-8.2f | %-8d | %-8d |",
                id, secondName, name, surname, address, balance, townTime, outTownTime);
    }

    public static String getTableCaption() {
        String header = String.format("| %-3s | %-12s | %-10s | %-20s | %-35s | %-8s | %-8s | %-8s |",
                "Id", "Фамилия", "Имя", "Отчество", "Адрес", "Баланс", "Гор.мин", "Межд.мин");
        return getLine() + "\n" + header + "\n" + getLine();
    }

    public static String getLine() {
        return "+-----+--------------+------------+----------------------+-------------------------------------+----------+----------+----------+";
    }

    public static void printTable(Phone[] phones) {
        if (phones.length == 0) {
            System.out.println("Записей нет.");
            return;
        }

        System.out.println(Phone.getTableCaption());

        for (int i = 0; i < phones.length; i++) {
            System.out.println(phones[i].toString());
        }

        System.out.println(Phone.getLine());
    }
    //

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return id == phone.id && Objects.equals(surname, phone.surname);
    }

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("data/input.txt");
        Scanner scanner = new Scanner(file);

        Scanner in = new Scanner(System.in);

        int size = scanner.nextInt();
        scanner.nextLine();

        Phone[] phones = new Phone[size];

        for (int i = 0; i < size; i++) {
            int id = scanner.nextInt();
            scanner.nextLine();

            String secondName = scanner.nextLine();
            String name = scanner.nextLine();
            String surName = scanner.nextLine();
            String address = scanner.nextLine();

            double balance = scanner.nextDouble();
            int townTime = scanner.nextInt();
            int outTownTime = scanner.nextInt();

            if (scanner.hasNextLine()) scanner.nextLine();

            phones[i] = new Phone(id, secondName, name, surName, address, balance, townTime, outTownTime);
        }

        System.out.println("список всех записей: ");
        printTable(phones);
        System.out.println();

        System.out.print("Введите лимит на внутригородские разговоры ");
        int limit = in.nextInt();

        System.out.println("сведения об абонентах, у которых время внутригородских разговоров превышает " + limit + " min: ");

        boolean flagTownTime = false;
        for(int i = 0; i < size; i++){
            if(phones[i].townTime > limit){
                flagTownTime = true;
                break;
            }
        }

        if(!flagTownTime){
            System.out.println("Таких абонентов нет");
        }
        else{
            System.out.println(phones[0].getTableCaption());

            for(int i = 0; i < size; i++){
                if(phones[i].townTime > limit){
                    System.out.println(phones[i].toString());
                    System.out.println(phones[i].getLine());
                }
            }
        }
        System.out.println();

        System.out.println("сведения об абонентах, которые пользовались междугородной связью: ");
        boolean flagOutTownTime = false;

        for(int i = 0; i < size; i++){
            if(phones[i].townTime > 0){
                flagOutTownTime = true;
                break;
            }
        }

        if(!flagOutTownTime){
            System.out.println("Таких абонентов нет");
        }
        else{
            System.out.println(phones[0].getTableCaption());

            for(int i = 0; i < size; i++){
                if(phones[i].townTime > 0){
                    System.out.println(phones[i].toString());
                    System.out.println(phones[i].getLine());
                }
            }
        }
        System.out.println();

        System.out.println("сведения об абонентах, имеющих отрицательный баланс: ");
        boolean flagBalance = false;

        for(int i = 0; i < size; i++){
            if(phones[i].balance < 0){
                flagBalance = true;
                break;
            }
        }

        if(!flagBalance){
            System.out.println("Таких абонентов нет");
        }
        else{
            System.out.println(phones[0].getTableCaption());

            for(int i = 0; i < size; i++){
                if(phones[i].balance < 0){
                    System.out.println(phones[i].toString());
                    System.out.println(phones[i].getLine());
                }
            }
        }
        System.out.println();


        System.out.println("список всех записей, отсортированный по размеру баланса: ");

        //сортировка пузырьком  :(
        for (int i = 0; i < phones.length - 1; i++) {
            for (int j = 0; j < phones.length - i - 1; j++) {
                if (phones[j].getBalance() > phones[j + 1].getBalance()) {
                    Phone temp = phones[j];

                    phones[j] = phones[j + 1];

                    phones[j + 1] = temp;
                }
            }
        }
        printTable(phones);
        System.out.println();

        scanner.close();
    }
}
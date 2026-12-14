package org.example;

public class homework {
    public static void main(String[] args) {

//        # 1
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("Чётное");
        } else {
            System.out.println("Нечётное");
        }

//        # 2
        int a = 15;
        int b = 23;

        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

//        # 3
        int newNumber = -5;
        if (newNumber < 0) {
            System.out.println("Отрицательное");
        } else if (newNumber > 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Ноль");
        }

//        # 4
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("Високосный");
        } else {
            System.out.println("Не високосный");
        }
    }
}

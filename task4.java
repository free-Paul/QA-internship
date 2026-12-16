package org.example;

import java.util.Arrays;
import java.util.Random;

public class Homework {
    public static void main(String[] args) {
        Random randomNums = new Random();
        int[] numbers = new int[10];
        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];
        int countEven = 0;
        int countOdd = 0;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = randomNums.nextInt(100) + 1;
            sum += numbers[i];

            if (max < numbers[i]) {
                max = numbers[i];
            }
            if (i == 0 || min > numbers[i]) {
                min = numbers[i];
            }

            if (numbers[i] % 2 == 0) {
                countEven++;
            } else {
                countOdd++;
            }
        }

        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Сумма: " + sum);
        System.out.println("Сред. ариф.: " + (double) sum / numbers.length);
        System.out.println("Макс.: " + max);
        System.out.println("Мин.: " + min);
        System.out.println("Чётные: " + countEven);
        System.out.println("Нечётные: " + countOdd);

        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
        System.out.println("Разв. массив: " + Arrays.toString(numbers));

        Arrays.sort(numbers);
        System.out.println("Отсорт. массив: " + Arrays.toString(numbers));
    }
}

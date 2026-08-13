package org.example;

import java.util.Arrays;

public class Lesson_1 {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        taskFive();
        method6();
        isNegative();
        printstring();
        leapYear();
        method10();
        method11();
        method12();
        method13();
        method14();
    }

    public static void printThreeWords(String[] args) {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");

    }

    public static void checkSumSign(String[] args) {
        int a = 3;
        int b = 2;
        int sum = a + b;
        if (sum >=0) {
            System.out.println("Сумма положительная");
        }else{
            System.out.println("Сумма отрицательная");
        }

    }

    public static void printColor(String[] args) {
        int value = 25;
        if (value <= 0) {
            System.out.println("Красный");
        }else if (value <=100) {
            System.out.println("Желтый");
        }else{
            System.out.println("Зеленый");
        }

    }

    public static void compareNumbers(String[] args) {
        int a = 5;
        int b = 3;
        if (a >= b) {
            System.out.println("a >= b");
        }else{
            System.out.println("a < b");
        }

    }

    public static void taskFive(int s, int m) {
        int sum = s + m;
        return sum >= 10 && sum <= 20;

    }

    public static void method6(int d) {
        if d (>= 0){
            System.out.println("Число положительное");
        }else{
            System.out.println("Число отрицательное");
        }

    }

    public static boolean isNegative(int number) {
        return number < 0;

    }

    public static void printstring(String text, int a) {
        for (int = 0, int < a, int ++) {
            System.out.println(text);
        }
    }

    public static boolean leapYear(int year) {
        return year %100! = 0 && year %4 == 0 || year %400 == 0;

    }

    public static void method10(String[] args) {
        int [] array = {1, 0, 1, 0, 0};
        for (int i = 0; i < args.length; i++) {
            array [i] = (array[i] > 0) ? 0 : 1;
        }
        System.out.println(Arrays.toString(array));

    }

    public static void method11() {
        int [] array = new int [100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        for (int value : array) {
            System.out.println(value + " ");

        }

    }

    public static void method12() {
        int[] s = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < s.length; i++) {
            if (s[i] < 6) {
                s[i] = s[i] * 2;
            } else {
            }
        }
        System.out.println(Arrays.toString(s));
    }

    public static void method13() {
        int size = 2;
        int[][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
            matrix[i][size - 1 - i] = 1;
        }
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }

    }

    public static int [] method14(int len, int initialValue) {
        int [] arr = new int [len];
        for (int i = 0; i < arr.length; i++) {
            arr [i] = initialValue;
        }
        return arr;

    }
}

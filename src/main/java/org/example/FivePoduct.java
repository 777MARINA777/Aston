package org.example;

public class FivePoduct {
    public static void main(String[] args) {
        Product[] cars = new Product[5];
        cars[0] = new Product("Lada Granta", 2026, "Avtovaz", "Russia", 29900, true);
        cars[1] = new Product("BMW X5", 2024, "BMW", "Germany", 85000, true);
        cars[2] = new Product("Saab 9-5", 2010, "Saab-Skania", "Sweden", 10000, false);
        cars[3] = new Product("Geely Atlas", 2026, "Белджи", "China", 78800, true);
        cars[4] = new Product("Peugeot 308", 2007, "PSA Group", "France", 34000, true);
        }
    }
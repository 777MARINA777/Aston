package org.example;

public class AllShape {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Фиолетовый", " Черный ", 3.0),
                new Triangle("Зеленый ", " Коричневый ", 2.0, 3.0, 3.0),
                new Rectangle("Синий ", " Красный ", 4.0, 9.0)
        };
        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}
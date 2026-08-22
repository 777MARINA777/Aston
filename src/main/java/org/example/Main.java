package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Мурзик");
        Cat cat2 = new Cat("Пушок");
        Dog dog1 = new Dog("Мухтар");
        Dog dog2 = new Dog("Бим");

        dog1.run(120);
        dog2.run(700);
        dog1.swim(5);
        dog2.swim(12);

        cat1.run(115);
        cat2.run(210);
        cat1.swim(2);
        cat2.swim(3);
        cat1.isHungry(3);
        System.out.println("Мурзик голоден " + cat1.isHungry());

        System.out.println("Всего животных: " + Animal.getCountAnimal());
        System.out.println("Котиков: " + Cat.getCountCat());
        System.out.println("Собак: " + Dog.getCountDog());
    }
    }


package org.example;

class Animal {
    protected static int countAnimal = 0;
    protected String name;

    public Animal(String name) {
        this.name = name;
        countAnimal++;
    }
    public static int getCountAnimal() {
        return countAnimal;
    }
    public void run(int range) {
        System.out.println("Может бегать " + range + "  м");
    }
    public void swim(int range) {
        System.out.println("Может плыть " + range + "  м");
    }
    public String getName() {
        return name;
    }
}


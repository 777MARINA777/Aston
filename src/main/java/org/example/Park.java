package org.example;

public class Park {
    private String name;
    public Park(String name) {
        this.name = name;
    }
    public class Attraction {
        private String attractionName;
        private String workingHours;
        private int price;

        public Attraction(String attractionName, String workingHours, int price) {
            this.attractionName = attractionName;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Аттракцион: " + attractionName);
            System.out.println("Время работы: " + workingHours);
            System.out.println("Цена: " + price);
        }
    }
        public static void main(String[] args) {
            Park park = new Park("Веселые забавы");
            Park.Attraction ferrisWheel = park.new Attraction("Колесо обозрения",
                    "10.00-19.00", 6);
            Park.Attraction rollerCoaster = park.new Attraction("Америнские горки",
                    "10.00-19.00", 9);
            ferrisWheel.printInfo();
            rollerCoaster.printInfo();
        }
    }

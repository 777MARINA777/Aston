package org.example;

public class Product {
    private String name;
    private int productionDate;
    private String manufacturer;
    private String country;
    private int price;
    private boolean bookingStatus;
    public Product (String name, int productionDate, String manufacturer,
                    String country, int price, boolean bookingStatus) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.bookingStatus = bookingStatus;
    }
    public static void main(String[] args) {
        Product dress = new Product( "Вечернее платье", 2026, "ТВОЕ",
                "Беларусь", 100, true);
        System.out.println("Модель платья: " + dress.name +  "Дата производства: " + dress.productionDate +
                 "Производитель: "+ dress.manufacturer +  "Страна происхождения: " + dress.country +
                 "Цена: " + dress.price +  "Состояние бронирования покупателем: " + (dress.bookingStatus ? "забронирован" :
                "незабронирован"));
    }
}

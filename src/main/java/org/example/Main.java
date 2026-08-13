package org.example;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Product product = new Product(
                "Телефон",
                "13.08.2026",
                "Apple",
                "Америка",
                1200.0,
                true
        );
       product.printInfo();


        Park park = new Park();

        Park.Attraction attraction = park.new Attraction(
                "Гонки",
                "9:00 - 21:00",
                5.50
        );

        attraction.printInfo();
    }
    }

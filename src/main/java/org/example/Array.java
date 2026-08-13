package org.example;

public class Array {

    public static void main(String[] args) {
        Product product = new Product(
                "Телефон",
                "10.06.2026",
                "Samsung",
                "Китай",
                890.00,
                true
        );

        product.printInfo();
        {

            Product[] productsArray = new Product[5];

            productsArray[0] = new Product(
                    "Samsung S25 Ultra",
                    "01.02.2025",
                    "Samsung Corp.",
                    "Китай",
                    1599,
                    true
            );

            productsArray[1] = new Product(
                    "iPhone 17 Pro",
                    "10.01.2025",
                    "Apple",
                    "USA",
                    4300,
                    false
            );

            productsArray[2] = new Product(
                    "Xiaomi 17",
                    "15.03.2025",
                    "Xiaomi",
                    "Китай",
                    4200,
                    true
            );

            productsArray[3] = new Product(
                    "Google Pixel 9",
                    "20.02.2025",
                    "Google",
                    "USA",
                    3800,
                    false
            );

            productsArray[4] = new Product(
                    "Huawei",
                    "05.04.2025",
                    "Huawei",
                    "China",
                    3100,
                    true
            );
        }
    }
}

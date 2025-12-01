package org.example;

public class Main {
    public static void main(String[] args) {

        System.out.println("### Створення Proxy для зображення 100x100 ###");
        Image image = new ImageProxy("nature_photo.png", 100, 100, 20, 20, 80, 80);

        System.out.println("\n--- 1. Спроба доступу ЗА МЕЖАМИ дозволеної області ---");
        System.out.println("Запит (10, 10): " + image.getPixelColor(10, 10)); // x < x1
        System.out.println("Запит (90, 90): " + image.getPixelColor(90, 90)); // x > x2
        System.out.println("Запит (50, 15): " + image.getPixelColor(50, 15)); // y < y1


        System.out.println("\n--- 2. Доступ до точок У МЕЖАХ дозволеної області ---");
        // При першому ж дозволеному запиті Proxy завантажить RealImage
        System.out.println("Запит (25, 25): " + image.getPixelColor(25, 25));

        // Повторний запит. RealImage вже завантажено, Proxy просто передає виклик
        System.out.println("Запит (50, 50): " + image.getPixelColor(50, 50));
        System.out.println("Запит (79, 79): " + image.getPixelColor(79, 79)); // x < x2, y < y2 (дозволено)


        System.out.println("\n--- 3. Комбіноване використання (обробка на межі) ---");
        System.out.println("Сканування області навколо точки (79, 79):");
        for (int x = 78; x <= 81; x++) {
            for (int y = 78; y <= 81; y++) {
                System.out.println("Обробка (" + x + ", " + y + "): " + image.getPixelColor(x, y));
            }
        }
        // (79, 79) - Дозволено
        // (80, 79) - Заборонено (x не < 80)
        // (79, 80) - Заборонено (y не < 80)
    }
}
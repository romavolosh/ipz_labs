package org.example;

/**
 * "Справжній" клас зображення (RealSubject).
 */
public class RealImage implements Image {
    private String filename;
    private String[][] pixels; // Імітація даних пікселів

    public RealImage(String filename, int width, int height) {
        this.filename = filename;
        System.out.println("--- ЗАВАНТАЖЕННЯ: Почалося завантаження реального зображення '" + filename + "' ---");

        try {
            Thread.sleep(1000); // Симуляція затримки
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        this.pixels = new String[width][height];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                pixels[i][j] = "Колір_(" + i + "," + j + ")";
            }
        }
        System.out.println("--- ЗАВАНТАЖЕННЯ: Зображення '" + filename + "' успішно завантажено. ---");
    }

    @Override
    public String getPixelColor(int x, int y) {
        // Прямий доступ до "даних"
        if (x >= 0 && x < pixels.length && y >= 0 && y < pixels[0].length) {
            return pixels[x][y];
        }
        return "ПОЗА МЕЖАМИ (з RealImage)";
    }
}
package org.example;


/**
 * (Proxy).
 */
public class ImageProxy implements Image {
    private RealImage realImage;

    private String filename;
    private int width;
    private int height;

    private int x1, y1, x2, y2;

    public ImageProxy(String filename, int width, int height, int x1, int y1, int x2, int y2) {
        this.filename = filename;
        this.width = width;
        this.height = height;

        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        System.out.println("Створено Proxy для '" + filename + "'. Дозволена зона: x(" + x1 + "..." + x2 + "), y(" + y1 + "..." + y2 + ")");
    }

    /**
     * Внутрішній метод для перевірки правил доступу.
     */
    private boolean checkAccess(int x, int y) {
        // x1 < x < x2 ТА y1 < y < y2
        return (x > this.x1 && x < this.x2 && y > this.y1 && y < this.y2);
    }

    @Override
    public String getPixelColor(int x, int y) {
        if (checkAccess(x, y)) {
            if (realImage == null) {
                realImage = new RealImage(filename, width, height);
            }

            return realImage.getPixelColor(x, y);
        } else {
            return "[ДОСТУП ЗАБОРОНЕНО до (" + x + "," + y + ") через Proxy]";
        }
    }
}
package org.example;

/**
 * Загальний інтерфейс для зображення (Subject).
 * Клієнтський код буде використовувати цей інтерфейс
 */
public interface Image {
    String getPixelColor(int x, int y);
}
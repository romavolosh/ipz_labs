package org.task2;

import java.util.Arrays;

public class IntArray {
    private int[] data;
    private SortStrategy strategy;
    private boolean ascending; // true - зростання, false - спадання

    public IntArray(int[] data) {
        this.data = data;
        this.ascending = true; // За замовчуванням - зростання
    }

    /**
     * Встановлення нової стратегії сортування.
     */
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
        System.out.println(">> Змінено стратегію на: " + strategy.getClass().getSimpleName());
    }

    /**
     * Встановлення напрямку сортування.
     */
    public void setAscending(boolean ascending) {
        this.ascending = ascending;
        System.out.println(">> Напрямок змінено на: " + (ascending ? "ЗРОСТАННЯ" : "СПАДАННЯ"));
    }

    /**
     * Виконання сортування використовуючи поточну стратегію.
     */
    public void sort() {
        if (strategy == null) {
            System.out.println("Помилка: Стратегія сортування не встановлена!");
            return;
        }
        strategy.sort(data, ascending);
    }

    /**
     * Вивід масиву на екран.
     */
    public void print() {
        System.out.print("Поточний масив: ");
        System.out.println(Arrays.toString(data));
    }
}
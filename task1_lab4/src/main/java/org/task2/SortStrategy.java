package org.task2;
/**
 * Інтерфейс Стратегії (Strategy).
 * Визначає загальний метод для всіх алгоритмів сортування.
 */
public interface SortStrategy {
    /**
     * @param data Масив для сортування.
     * @param ascending Напрямок: true - зростання, false - спадання.
     */
    void sort(int[] data, boolean ascending);
}
package org.task2;

public class BubbleSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        System.out.println("   [BubbleSort] Початок сортування...");
        int n = data.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                 /** Логіка напрямку:
                 * Якщо ascending=true, міняємо, якщо лівий > правий.
                 * Якщо ascending=false, міняємо, якщо лівий < правий.
                 */
                boolean condition = ascending ? (data[j] > data[j + 1]) : (data[j] < data[j + 1]);

                if (condition) {
                    // Swap
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    swapped = true;
                }
            }
            /** Якщо за прохід не було замін - масив вже відсортований
             *
             */
            if (!swapped) break;
        }
    }
}
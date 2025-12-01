package org.task2;

public class SelectionSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        System.out.println("   [SelectionSort] Початок сортування...");
        int n = data.length;

        for (int i = 0; i < n - 1; i++) {
            int targetIndex = i;

            for (int j = i + 1; j < n; j++) {
                /** Якщо зростання -> шукаємо мінімум (data[j] < data[targetIndex])
                 * Якщо спадання -> шукаємо максимум (data[j] > data[targetIndex])
                 */

                boolean condition = ascending ? (data[j] < data[targetIndex]) : (data[j] > data[targetIndex]);

                if (condition) {
                    targetIndex = j;
                }
            }

            if (targetIndex != i) {
                int temp = data[targetIndex];
                data[targetIndex] = data[i];
                data[i] = temp;
            }
        }
    }
}
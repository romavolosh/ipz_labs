package org.task2;

public class QuickSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        System.out.println("   [QuickSort] Початок сортування...");
        quickSort(data, 0, data.length - 1, ascending);
    }

    private void quickSort(int[] arr, int low, int high, boolean ascending) {
        if (low < high) {
            int pi = partition(arr, low, high, ascending);

            quickSort(arr, low, pi - 1, ascending);
            quickSort(arr, pi + 1, high, ascending);
        }
    }

    private int partition(int[] arr, int low, int high, boolean ascending) {
        int pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Умова сортування залежно від напрямку
            boolean condition = ascending ? (arr[j] < pivot) : (arr[j] > pivot);

            if (condition) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Swap arr[i+1] and arr[high] (or pivot)
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
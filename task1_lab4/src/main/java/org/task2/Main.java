package org.task2;

public class Main {
    public static void main(String[] args) {
        // Початкові дані
        int[] numbers = {23, 5, 12, 89, 1, 45, 7, 99, 0, 15};

        // 1. Створення об'єкта
        IntArray arrayContainer = new IntArray(numbers);
        arrayContainer.print();

        System.out.println("\n--- ТЕСТ 1: Bubble Sort (Зростання) ---");
        arrayContainer.setStrategy(new BubbleSortStrategy());
        arrayContainer.setAscending(true);
        arrayContainer.sort();
        arrayContainer.print();

        System.out.println("\n--- ТЕСТ 2: Selection Sort (Спадання) ---");
        // Змінюємо стратегію та напрямок "на льоту"
        arrayContainer.setStrategy(new SelectionSortStrategy());
        arrayContainer.setAscending(false);

        // Для наочності додамо нові числа або перемішаємо (але тут просто відсортуємо той самий масив назад)
        arrayContainer.sort();
        arrayContainer.print();

        System.out.println("\n--- ТЕСТ 3: Quick Sort (Зростання) ---");
        // Знову змінюємо стратегію
        arrayContainer.setStrategy(new QuickSortStrategy());
        arrayContainer.setAscending(true);
        arrayContainer.sort();
        arrayContainer.print();
    }
}
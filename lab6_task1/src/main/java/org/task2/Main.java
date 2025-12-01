package org.task2;
/**
 * Головний клас для демонстрації роботи впорядкованого списку та ітератора.
 */
public class Main {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        // 1. Створення списку
        IntegerList orderedList = new OrderedIntegerList();

        // 2. Додавання чисел у довільному порядку
        System.out.println("Додаємо елементи: 15, 2, 8, 1, 50, 2");
        orderedList.add(15);
        orderedList.add(2);
        orderedList.add(8);
        orderedList.add(1);
        orderedList.add(50);
        orderedList.add(2); // Дублікат для перевірки

        // 3. Отримання ітератора
        Iterator iterator = orderedList.createIterator();

        // 4. Послідовний обхід та виведення
        System.out.println("\nРезультат обходу списку за допомогою ітератора (має бути впорядкований):");

        while (iterator.hasNext()) {
            Integer number = iterator.next();
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
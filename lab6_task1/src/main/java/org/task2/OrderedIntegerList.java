package org.task2;
import java.util.ArrayList;
import java.util.List;

/**
 * Конкретна реалізація лінійного списку цілих чисел.
 * Цей клас гарантує, що елементи зберігаються у відсортованому порядку (за зростанням).
 */
public class OrderedIntegerList implements IntegerList {

    /**
     * Внутрішнє сховище елементів.
     */
    private List<Integer> elements;

    /**
     * Конструктор за замовчуванням. Ініціалізує порожній список.
     */
    public OrderedIntegerList() {
        this.elements = new ArrayList<>();
    }

    /**
     * Додає елемент у список, вставляючи його у правильну позицію
     * для збереження сортування за зростанням.
     *
     * @param value ціле число для додавання
     */
    @Override
    public void add(Integer value) {
        int i = 0;
        // Знаходимо позицію, де поточний елемент більший за value
        while (i < elements.size() && elements.get(i) < value) {
            i++;
        }
        elements.add(i, value);
    }

    /**
     * Отримує елемент за індексом.
     *
     * @param index індекс елемента
     * @return значення елемента
     */
    @Override
    public Integer get(int index) {
        return elements.get(index);
    }

    /**
     * Видаляє елемент зі списку.
     *
     * @param value значення для видалення
     * @return true, якщо видалення успішне
     */
    @Override
    public boolean remove(Integer value) {
        return elements.remove(value);
    }

    /**
     * Повертає кількість елементів.
     *
     * @return розмір списку
     */
    @Override
    public int size() {
        return elements.size();
    }

    /**
     * Створює та повертає ітератор для цього списку.
     *
     * @return новий екземпляр OrderedIterator
     */
    @Override
    public Iterator createIterator() {
        return new OrderedIterator(this);
    }
}
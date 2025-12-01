package org.task2;
/**
 * Реалізація ітератора для класу OrderedIntegerList.
 * Забезпечує послідовний обхід елементів від початку до кінця (прямий порядок).
 */
public class OrderedIterator implements Iterator {

    /**
     * Посилання на список, який обходиться.
     */
    private OrderedIntegerList list;

    /**
     * Поточна позиція (індекс) ітератора в списку.
     */
    private int currentPosition;

    /**
     * Конструктор ітератора.
     *
     * @param list список, для якого створюється ітератор
     */
    public OrderedIterator(OrderedIntegerList list) {
        this.list = list;
        this.currentPosition = 0;
    }

    /**
     * Перевіряє, чи не вийшов поточний індекс за межі списку.
     *
     * @return true, якщо є ще елементи
     */
    @Override
    public boolean hasNext() {
        return currentPosition < list.size();
    }

    /**
     * Повертає поточний елемент і переходить до наступного.
     *
     * @return поточне число
     */
    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("Більше немає елементів у списку.");
        }
        Integer value = list.get(currentPosition);
        currentPosition++;
        return value;
    }
}
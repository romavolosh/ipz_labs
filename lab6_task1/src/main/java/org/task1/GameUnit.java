package org.task1;
/**
 * Клас, що представляє конкретний неподільний елемент гри (наприклад, персонаж, меч, перешкода).
 * Не містить вкладених піделементів.
 */
public class GameUnit implements GameElement {
    private String name;

    /**
     * Конструктор для створення ігрового об'єкта.
     *
     * @param name назва об'єкта
     */
    public GameUnit(String name) {
        this.name = name;
    }

    /**
     * Реалізація поверхневого клонування.
     * Для простих об'єктів без вкладених посилань (листових елементів)
     * поверхневе клонування фактично створює повноцінну копію полів.
     *
     * @return копія об'єкта
     */
    @Override
    public GameElement clone() {
        try {
            return (GameUnit) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Реалізація глибокого клонування.
     * Для листових елементів воно ідентичне звичайному клонуванню,
     * оскільки немає вкладених об'єктів для рекурсивного копіювання.
     *
     * @return копія об'єкта
     */
    @Override
    public GameElement deepClone() {
        return this.clone();
    }

    /**
     * Встановлює нову назву об'єкта.
     *
     * @param name нова назва
     */
    @Override
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Повертає поточну назву об'єкта.
     *
     * @return назва
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Виводить інформацію про об'єкт у консоль.
     *
     * @param indent рядок відступу
     */
    @Override
    public void display(String indent) {
        System.out.println(indent + "- Об'єкт: " + name + " (Hash: " + System.identityHashCode(this) + ")");
    }
}
package org.task1;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє складений елемент гри (Composite).
 * Може містити інші елементи (GameElement), наприклад, кімната з предметами
 * або рівень з кімнатами.
 */
public class GameComposite implements GameElement {
    private String name;
    private List<GameElement> children = new ArrayList<>();

    /**
     * Конструктор для створення складеного елемента.
     *
     * @param name назва контейнера (рівня, кімнати)
     */
    public GameComposite(String name) {
        this.name = name;
    }

    /**
     * Додає дочірній елемент до структури.
     *
     * @param element елемент для додавання
     */
    public void addElement(GameElement element) {
        children.add(element);
    }

    /**
     * Отримує список дочірніх елементів.
     *
     * @return список елементів
     */
    public List<GameElement> getChildren() {
        return children;
    }

    /**
     * Реалізація поверхневого клонування.
     * Створює новий об'єкт-контейнер, але копіює посилання на дочірні елементи
     * зі старого списку в новий. Самі дочірні елементи не клонуються.
     * Зміни у дочірніх елементах клона відобразяться в оригіналі.
     *
     * @return поверхнева копія контейнера
     */
    @Override
    public GameElement clone() {
        try {
            GameComposite copy = (GameComposite) super.clone();
            // Створюємо новий список, але наповнюємо його посиланнями на ТІ САМІ об'єкти
            copy.children = new ArrayList<>(this.children);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Реалізація глибокого клонування.
     * Створює новий об'єкт-контейнер і рекурсивно викликає deepClone()
     * для кожного дочірнього елемента.
     * Зміни у клоні не вплинуть на оригінал.
     *
     * @return глибока копія контейнера
     */
    @Override
    public GameElement deepClone() {
        try {
            GameComposite copy = (GameComposite) super.clone();
            copy.children = new ArrayList<>();
            // Рекурсивно клонуємо кожен елемент списку
            for (GameElement element : this.children) {
                copy.children.add(element.deepClone());
            }
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Встановлює нову назву контейнера.
     *
     * @param name нова назва
     */
    @Override
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Повертає назву контейнера.
     *
     * @return назва
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Рекурсивно відображає структуру контейнера та його вміст.
     *
     * @param indent рядок відступу
     */
    @Override
    public void display(String indent) {
        System.out.println(indent + "+ Локація: " + name + " (Hash: " + System.identityHashCode(this) + ")");
        for (GameElement element : children) {
            element.display(indent + "    ");
        }
    }
}
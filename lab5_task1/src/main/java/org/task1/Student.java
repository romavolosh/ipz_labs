package org.task1;
/**
 * Клас, що представляє студента університету.
 * Є листовим елементом структури.
 */
public class Student implements UniversityElement {
    private String name;

    /**
     * Конструктор для створення студента.
     *
     * @param name ім'я студента
     */
    public Student(String name) {
        this.name = name;
    }

    /**
     * Повертає ім'я студента.
     *
     * @return ім'я студента
     */
    public String getName() {
        return name;
    }

    /**
     * Реалізація методу accept. Викликає метод visit для студента у відвідувача.
     *
     * @param visitor відвідувач
     */
    @Override
    public void accept(UniversityVisitor visitor) {
        visitor.visit(this);
    }
}
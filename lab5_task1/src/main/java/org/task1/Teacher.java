package org.task1;
/**
 * Клас, що представляє викладача університету.
 * Є листовим елементом структури.
 */
public class Teacher implements UniversityElement {
    private String name;
    private double salary;

    /**
     * Конструктор для створення викладача.
     *
     * @param name   ім'я викладача
     * @param salary заробітна плата викладача
     */
    public Teacher(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /**
     * Повертає ім'я викладача.
     *
     * @return ім'я викладача
     */
    public String getName() {
        return name;
    }

    /**
     * Повертає заробітну плату викладача.
     *
     * @return розмір заробітної плати
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Реалізація методу accept. Викликає метод visit для викладача у відвідувача.
     *
     * @param visitor відвідувач
     */
    @Override
    public void accept(UniversityVisitor visitor) {
        visitor.visit(this);
    }
}
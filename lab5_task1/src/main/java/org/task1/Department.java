package org.task1;
import java.util.ArrayList;
import java.util.List;
/**
 * Клас, що представляє кафедру університету.
 * Є складеним елементом, який може містити студентів та викладачів.
 */
public class Department implements UniversityElement {
    private String name;
    private List<UniversityElement> elements = new ArrayList<>();

    /**
     * Конструктор для створення кафедри.
     *
     * @param name назва кафедри
     */
    public Department(String name) {
        this.name = name;
    }

    /**
     * Додає підлеглий елемент (студента або викладача) до кафедри.
     *
     * @param element елемент для додавання
     */
    public void addElement(UniversityElement element) {
        elements.add(element);
    }

    /**
     * Повертає список елементів кафедри.
     *
     * @return список елементів
     */
    public List<UniversityElement> getElements() {
        return elements;
    }

    /**
     * Повертає назву кафедри.
     *
     * @return назва кафедри
     */
    public String getName() {
        return name;
    }

    /**
     * Реалізація методу accept. Передає себе відвідувачу.
     *
     * @param visitor відвідувач
     */
    @Override
    public void accept(UniversityVisitor visitor) {
        visitor.visit(this);
    }
}
package org.task1;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє університет.
 * Є комплексним елементом, що може містити кафедри та інші структурні одиниці.
 */
public class University implements UniversityElement {
    private String name;
    private List<UniversityElement> elements = new ArrayList<>();

    /**
     * Конструктор для створення університету.
     *
     * @param name назва університету
     */
    public University(String name) {
        this.name = name;
    }

    /**
     * Додає структурний елемент до університету.
     *
     * @param element елемент для додавання (кафедра, викладач тощо)
     */
    public void addElement(UniversityElement element) {
        elements.add(element);
    }

    /**
     * Повертає список елементів університету.
     *
     * @return список елементів
     */
    public List<UniversityElement> getElements() {
        return elements;
    }

    /**
     * Повертає назву університету.
     *
     * @return назва університету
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
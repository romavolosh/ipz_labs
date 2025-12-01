package org.task1;
/**
 * Реалізація відвідувача для підрахунку загальної кількості студентів
 * у структурі університету.
 */
public class StudentCountVisitor implements UniversityVisitor {
    private int count = 0;

    /**
     * Обробка студента: збільшує лічильник на 1.
     *
     * @param student об'єкт студента
     */
    @Override
    public void visit(Student student) {
        count++;
    }

    /**
     * Обробка викладача: ігнорується при підрахунку студентів.
     *
     * @param teacher об'єкт викладача
     */
    @Override
    public void visit(Teacher teacher) {
        // Викладачі не враховуються при підрахунку студентів
    }

    /**
     * Обробка кафедри: рекурсивно обходить всі вкладені елементи кафедри.
     *
     * @param department об'єкт кафедри
     */
    @Override
    public void visit(Department department) {
        for (UniversityElement element : department.getElements()) {
            element.accept(this);
        }
    }

    /**
     * Обробка університету: рекурсивно обходить всі вкладені елементи університету.
     *
     * @param university об'єкт університету
     */
    @Override
    public void visit(University university) {
        for (UniversityElement element : university.getElements()) {
            element.accept(this);
        }
    }

    /**
     * Повертає загальну кількість знайдених студентів.
     *
     * @return кількість студентів
     */
    public int getStudentCount() {
        return count;
    }
}
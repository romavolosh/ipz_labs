package org.task1;
/**
 * Реалізація відвідувача для обчислення загальної суми заробітної плати
 * всіх викладачів університету.
 */
public class SalarySumVisitor implements UniversityVisitor {
    private double totalSalary = 0;

    /**
     * Обробка студента: ігнорується, оскільки студенти не мають зарплати.
     *
     * @param student об'єкт студента
     */
    @Override
    public void visit(Student student) {
        // Студенти не отримують зарплату в контексті цієї задачі
    }

    /**
     * Обробка викладача: додає зарплату викладача до загальної суми.
     *
     * @param teacher об'єкт викладача
     */
    @Override
    public void visit(Teacher teacher) {
        totalSalary += teacher.getSalary();
    }

    /**
     * Обробка кафедри: рекурсивно обходить елементи для пошуку викладачів.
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
     * Обробка університету: рекурсивно обходить елементи для пошуку викладачів.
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
     * Повертає загальну суму зарплат.
     *
     * @return сума зарплат
     */
    public double getTotalSalary() {
        return totalSalary;
    }
}
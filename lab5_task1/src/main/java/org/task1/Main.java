package org.task1;
/**
 * Головний клас для демонстрації роботи системи.
 */
public class Main {

    /**
     * Створює структуру університету та застосовує до неї різні операції (Visitors).
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {

        Teacher t1 = new Teacher("Васильєва М. Д.", 1500000);
        Teacher t2 = new Teacher("Марія Іваненко", 18000);
        Teacher t3 = new Teacher("Іван Мариненко", 12000);

        Student s1 = new Student("Смічик Олексій");
        Student s2 = new Student("Кожемяка Денис");
        Student s3 = new Student("Якубін Олександр");
        Student s4 = new Student("Волошин Роман");

        Department csDept = new Department("Комп'ютерних наук");
        csDept.addElement(t1);
        csDept.addElement(s1);
        csDept.addElement(s2);

        Department mathDept = new Department("Вищої математики");
        mathDept.addElement(t2);
        mathDept.addElement(t3);
        mathDept.addElement(s3);

        University university = new University("Національний Технічний Університет");
        university.addElement(csDept);
        university.addElement(mathDept);

        university.addElement(s4);

        System.out.println("--- Структура Університету ---");
        DisplayStructureVisitor displayVisitor = new DisplayStructureVisitor();
        university.accept(displayVisitor);

        System.out.println("\n--- Статистика студентів ---");
        StudentCountVisitor studentCounter = new StudentCountVisitor();
        university.accept(studentCounter);
        System.out.println("Всього студентів в університеті: " + studentCounter.getStudentCount());

        System.out.println("\n--- Фінансова статистика ---");
        SalarySumVisitor salaryCounter = new SalarySumVisitor();
        university.accept(salaryCounter);
        System.out.println("Загальний фонд заробітної плати викладачів: " + salaryCounter.getTotalSalary());
    }
}
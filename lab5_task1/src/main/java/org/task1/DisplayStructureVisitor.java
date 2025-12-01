package org.task1;
/**
 * Реалізація відвідувача для виведення ієрархічної структури університету в консоль.
 */
public class DisplayStructureVisitor implements UniversityVisitor {
    private int indentLevel = 0;

    /**
     * Допоміжний метод для створення відступу залежно від рівня вкладеності.
     *
     * @return рядок з пробілами
     */
    private String getIndent() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indentLevel; i++) {
            sb.append("    ");
        }
        return sb.toString();
    }

    /**
     * Відображає інформацію про студента.
     *
     * @param student об'єкт студента
     */
    @Override
    public void visit(Student student) {
        System.out.println(getIndent() + "- Студент: " + student.getName());
    }

    /**
     * Відображає інформацію про викладача.
     *
     * @param teacher об'єкт викладача
     */
    @Override
    public void visit(Teacher teacher) {
        System.out.println(getIndent() + "- Викладач: " + teacher.getName() +
                " (Зарплата: " + teacher.getSalary() + ")");
    }

    /**
     * Відображає кафедру та її вміст. Збільшує відступ перед обходом вмісту.
     *
     * @param department об'єкт кафедри
     */
    @Override
    public void visit(Department department) {
        System.out.println(getIndent() + "[Кафедра: " + department.getName() + "]");
        indentLevel++;
        for (UniversityElement element : department.getElements()) {
            element.accept(this);
        }
        indentLevel--;
    }

    /**
     * Відображає університет та його вміст. Збільшує відступ перед обходом вмісту.
     *
     * @param university об'єкт університету
     */
    @Override
    public void visit(University university) {
        System.out.println(getIndent() + "[УНІВЕРСИТЕТ: " + university.getName() + "]");
        indentLevel++;
        for (UniversityElement element : university.getElements()) {
            element.accept(this);
        }
        indentLevel--;
    }
}
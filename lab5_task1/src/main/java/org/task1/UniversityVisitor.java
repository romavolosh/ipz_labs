package org.task1;
/**
 * Інтерфейс відвідувача (Visitor), який описує набір операцій,
 * що можуть бути виконані над елементами структури університету.
 */
public interface UniversityVisitor {

    /**
     * Виконує дію над об'єктом студента.
     *
     * @param student об'єкт студента
     */
    void visit(Student student);

    /**
     * Виконує дію над об'єктом викладача.
     *
     * @param teacher об'єкт викладача
     */
    void visit(Teacher teacher);

    /**
     * Виконує дію над об'єктом кафедри.
     *
     * @param department об'єкт кафедри
     */
    void visit(Department department);

    /**
     * Виконує дію над об'єктом університету.
     *
     * @param university об'єкт університету
     */
    void visit(University university);
}
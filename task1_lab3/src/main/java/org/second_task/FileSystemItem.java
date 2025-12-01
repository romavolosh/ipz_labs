package org.second_task;

// FileSystemItem.java
/**
 * Абстрактний базовий клас (Component).
 */
public abstract class FileSystemItem {
    protected String name;

    public FileSystemItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Головний метод, який мають реалізувати всі нащадки.
     * @return Розмір елемента у байтах.
     */
    public abstract int getSize();
}
package org.second_task;

import java.util.ArrayList;
import java.util.List;

/**
 * "Компонувальник" (Composite).
 * Представляє папку, яка може містити інші елементи
 */
public class Folder extends FileSystemItem {

    private List<FileSystemItem> children = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    /**
     * Додає дочірній елемент (файл або папку) до цієї папки.
     */
    public void add(FileSystemItem item) {
        children.add(item);
    }

    /**
     * Видаляє дочірній елемент.
     */
    public void remove(FileSystemItem item) {
        children.remove(item);
    }

    /**
     * Для папки розмір - це сума розмірів усіх її дочірніх елементів.
     */
    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemItem item : children) {
            totalSize += item.getSize();
        }
        return totalSize;
    }
}
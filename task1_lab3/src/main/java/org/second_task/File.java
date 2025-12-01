package org.second_task;

/**
 * "Листок" (Leaf) у патерні Компонувальник.
 * Представляє окремий файл з конкретним розміром.
 */
public class File extends FileSystemItem {
    private int size;

    public File(String name, int size) {
        super(name);
        this.size = size;
    }

    /**
     * Для файлу розмір - це просто його власний розмір.
     */
    @Override
    public int getSize() {
        return this.size;
    }
}
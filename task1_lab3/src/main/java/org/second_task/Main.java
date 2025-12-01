package org.second_task;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- 1. Демонстрація окремого файлу ---");
        FileSystemItem fileA = new File("report.pdf", 120);
        System.out.println("Файл: " + fileA.getName() + ", Розмір: " + fileA.getSize() + " байт");

        System.out.println("\n--- 2. Демонстрація папки з файлами ---");
        Folder documents = new Folder("Documents");
        documents.add(new File("resume.docx", 55));
        documents.add(new File("budget.xlsx", 30));

        System.out.println("Папка: " + documents.getName() + ", Загальний розмір: " + documents.getSize() + " байт");

        System.out.println("\n--- 3. Демонстрація багаторівневої структури ---");

        Folder root = new Folder("C_Drive");
        root.add(new File("config.sys", 10));

        root.add(documents);

        // Створюємо нову вкладену папку "Pictures"
        Folder pictures = new Folder("Pictures");
        pictures.add(new File("photo1.jpg", 250));
        pictures.add(new File("photo2.png", 400));

        Folder vacation = new Folder("Vacation_2025");
        vacation.add(new File("IMG_1001.jpg", 1000));

        pictures.add(vacation);

        root.add(pictures);

        System.out.println("Папка: " + vacation.getName() + ", Розмір: " + vacation.getSize() + " байт");

        System.out.println("Папка: " + pictures.getName() + ", Розмір: " + pictures.getSize() + " байт");

        System.out.println("Папка: " + root.getName() + ", Загальний розмір: " + root.getSize() + " байт");
    }
}
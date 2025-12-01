package org.task1;
/**
 * Головний клас для демонстрації роботи прототипу (клонування)
 * в композитній структурі ігрового світу.
 */
public class Main {

    /**
     * Точка входу в програму.
     * Демонструє створення структури, поверхневе та глибоке клонування,
     * а також вплив змін на оригінал та копії.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        // 1. Створення оригінальної структури
        System.out.println("============== 1. СТВОРЕННЯ ОРИГІНАЛУ ==============");
        GameComposite level1 = new GameComposite("Рівень 1: Підземелля");

        GameComposite roomA = new GameComposite("Кімната А (Скарбниця)");
        GameUnit hero = new GameUnit("Лицар");
        GameUnit chest = new GameUnit("Золота скриня");

        roomA.addElement(hero);
        roomA.addElement(chest);
        level1.addElement(roomA);

        System.out.println("ОРИГІНАЛ:");
        level1.display("");

        // 2. Демонстрація поверхневого клонування
        System.out.println("\n============== 2. ПОВЕРХНЕВЕ КЛОНУВАННЯ ==============");
        GameComposite shallowCopyLevel = (GameComposite) level1.clone();

        System.out.println("Змінюємо ім'я героя в ПОВЕРХНЕВІЙ копії на 'Зрадник'...");
        // Отримуємо доступ до героя через структуру копії
        GameComposite shallowRoom = (GameComposite) shallowCopyLevel.getChildren().get(0);
        GameUnit shallowHero = (GameUnit) shallowRoom.getChildren().get(0);
        shallowHero.setName("Зрадник"); // Ця зміна вплине на оригінал!

        System.out.println("\n--- Перевірка після зміни в shallowCopy ---");
        System.out.println("КОПІЯ (Shallow):");
        shallowCopyLevel.display("");
        System.out.println("ОРИГІНАЛ (Чи змінився він?):");
        level1.display("");

        // Відновлюємо ім'я для чистоти наступного тесту
        hero.setName("Лицар");

        // 3. Демонстрація глибокого клонування
        System.out.println("\n============== 3. ГЛИБОКЕ КЛОНУВАННЯ ==============");
        GameComposite deepCopyLevel = (GameComposite) level1.deepClone();

        System.out.println("Змінюємо ім'я героя в ГЛИБОКІЙ копії на 'Паладин'...");
        GameComposite deepRoom = (GameComposite) deepCopyLevel.getChildren().get(0);
        GameUnit deepHero = (GameUnit) deepRoom.getChildren().get(0);
        deepHero.setName("Паладин"); // Ця зміна НЕ вплине на оригінал

        System.out.println("\n--- Перевірка після зміни в deepCopy ---");
        System.out.println("КОПІЯ (Deep):");
        deepCopyLevel.display("");
        System.out.println("ОРИГІНАЛ (Чи змінився він?):");
        level1.display("");
    }
}
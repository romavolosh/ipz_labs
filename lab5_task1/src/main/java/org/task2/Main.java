package org.task2;
/**
 * Головний клас для демонстрації роботи машини станів TCP-з'єднання.
 */
public class Main {

    /**
     * Демонструє переходи між станами LISTENING, ESTABLISHED та CLOSED,
     * а також зміну поведінки методів send/receive.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        System.out.println("--- Створення з'єднання (LISTENING) ---");
        TCPConnection connection = new TCPConnection(new ListeningState());

        connection.send("Привіт, світ!");

        connection.open();

        System.out.println("\n--- Симуляція вхідного підключення ---");
        connection.receive();

        System.out.println("\n--- Робота в активному режимі (ESTABLISHED) ---");
        connection.send("HTTP 200 OK");
        connection.receive();

        System.out.println("\n--- Закриття з'єднання ---");
        connection.close();

        System.out.println("\n--- Перевірка після закриття (CLOSED) ---");
        connection.send("Дані після закриття");
        connection.receive();

        System.out.println("\n--- Спроба відновити з'єднання ---");
        connection.open();
    }
}
package org.task2;
/**
 * Клас, що реалізує стан CLOSED (закрите з'єднання).
 * У цьому стані неможливо передавати або отримувати дані, але можна відкрити з'єднання.
 */
public class ClosedState implements ConnectionState {

    /**
     * Відкриває з'єднання, переходячи у стан LISTENING.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void open(TCPConnection connection) {
        System.out.println("[CLOSED] -> Відкриття з'єднання... Перехід у стан LISTENING.");
        connection.setState(new ListeningState());
    }

    /**
     * Повідомляє, що з'єднання вже закрите.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void close(TCPConnection connection) {
        System.out.println("[CLOSED] -> З'єднання вже закрите.");
    }

    /**
     * Забороняє відправку даних у закритому стані.
     *
     * @param connection контекст з'єднання
     * @param data       дані
     */
    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("[CLOSED] -> Помилка: Неможливо відправити дані. З'єднання закрите.");
    }

    /**
     * Забороняє отримання даних у закритому стані.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void receive(TCPConnection connection) {
        System.out.println("[CLOSED] -> Помилка: Неможливо отримати дані. З'єднання закрите.");
    }
}
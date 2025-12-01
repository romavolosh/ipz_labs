package org.task2;
/**
 * Клас, що реалізує стан LISTENING (очікування вхідних підключень).
 * Дозволяє перехід до активного з'єднання або закриття.
 */
public class ListeningState implements ConnectionState {

    /**
     * Повідомляє, що з'єднання вже відкрите і слухає порт.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void open(TCPConnection connection) {
        System.out.println("[LISTENING] -> З'єднання вже відкрите і очікує клієнтів.");
    }

    /**
     * Закриває з'єднання, повертаючись у стан CLOSED.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void close(TCPConnection connection) {
        System.out.println("[LISTENING] -> Зупинка прослуховування. Перехід у стан CLOSED.");
        connection.setState(new ClosedState());
    }

    /**
     * Забороняє пряму відправку даних, доки з'єднання не встановлено остаточно.
     *
     * @param connection контекст з'єднання
     * @param data       дані
     */
    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("[LISTENING] -> Помилка: Неможливо відправити дані. Чекаємо на клієнта.");
    }

    /**
     * Симулює отримання запиту на з'єднання від клієнта (Handshake).
     * Переводить стан у ESTABLISHED.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void receive(TCPConnection connection) {
        System.out.println("[LISTENING] -> Отримано запит на з'єднання (SYN). Встановлення зв'язку... Перехід у стан ESTABLISHED.");
        connection.setState(new EstablishedState());
    }
}
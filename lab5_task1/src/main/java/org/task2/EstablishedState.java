package org.task2;
/**
 * Клас, що реалізує стан ESTABLISHED (активне з'єднання).
 * У цьому стані дозволено повноцінний обмін даними.
 */
public class EstablishedState implements ConnectionState {

    /**
     * Повідомляє, що з'єднання вже встановлено.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void open(TCPConnection connection) {
        System.out.println("[ESTABLISHED] -> З'єднання вже активне.");
    }

    /**
     * Закриває активне з'єднання, переходячи у стан CLOSED.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void close(TCPConnection connection) {
        System.out.println("[ESTABLISHED] -> Завершення сеансу. Перехід у стан CLOSED.");
        connection.setState(new ClosedState());
    }

    /**
     * Здійснює відправку даних.
     *
     * @param connection контекст з'єднання
     * @param data дані для відправки
     */
    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("[ESTABLISHED] -> Відправка даних: '" + data + "' ... Успішно.");
    }

    /**
     * Здійснює отримання даних.
     *
     * @param connection контекст з'єднання
     */
    @Override
    public void receive(TCPConnection connection) {
        System.out.println("[ESTABLISHED] -> Отримання нових даних... Успішно.");
    }
}
package org.task2;
/**
 * Клас, що представляє TCP-з'єднання.
 * Виступає контекстом у патерні State. Делегує виконання операцій поточному об'єкту стану.
 */
public class TCPConnection {

    /**
     * Поточний стан з'єднання.
     */
    private ConnectionState state;

    /**
     * Конструктор, що створює з'єднання з початковим станом.
     *
     * @param initialState початковий стан з'єднання
     */
    public TCPConnection(ConnectionState initialState) {
        this.state = initialState;
    }

    /**
     * Змінює поточний стан з'єднання.
     *
     * @param state новий стан
     */
    public void setState(ConnectionState state) {
        this.state = state;
    }

    /**
     * Делегує операцію відкриття поточному стану.
     */
    public void open() {
        state.open(this);
    }

    /**
     * Делегує операцію закриття поточному стану.
     */
    public void close() {
        state.close(this);
    }

    /**
     * Делегує операцію відправки даних поточному стану.
     *
     * @param data дані для відправки
     */
    public void send(String data) {
        state.send(this, data);
    }

    /**
     * Делегує операцію отримання даних поточному стану.
     */
    public void receive() {
        state.receive(this);
    }
}
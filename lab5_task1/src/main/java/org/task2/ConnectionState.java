package org.task2;

/**
 * Інтерфейс, що описує стан TCP-з'єднання та дії, які можна в ньому виконувати.
 * Реалізує патерн State.
 */
public interface ConnectionState {

    /**
     * Спроба відкрити з'єднання.
     *
     * @param connection посилання на контекст (саме з'єднання) для можливості зміни стану
     */
    void open(TCPConnection connection);

    /**
     * Спроба закрити з'єднання.
     *
     * @param connection посилання на контекст (саме з'єднання) для можливості зміни стану
     */
    void close(TCPConnection connection);

    /**
     * Відправка даних через з'єднання.
     *
     * @param connection посилання на контекст
     * @param data       рядок даних для відправки
     */
    void send(TCPConnection connection, String data);

    /**
     * Отримання даних через з'єднання.
     *
     * @param connection посилання на контекст
     */
    void receive(TCPConnection connection);
}
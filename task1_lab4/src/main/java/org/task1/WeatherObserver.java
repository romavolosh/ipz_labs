package org.task1;
/**
 * Інтерфейс підписника (Observer).
 * Визначає метод, який викликає метеостанція при зміні даних.
 */
public interface WeatherObserver {
    void update(double temperature, double humidity, String skyCondition);
}

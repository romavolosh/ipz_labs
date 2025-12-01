package org.task1;
import java.util.ArrayList;
import java.util.List;
/**
 * Метеостанція (Subject).
 * Зберігає стан погоди та сповіщає підписників про зміни.
 */
public class WeatherStation {
    private List<WeatherObserver> observers;

    private double temperature;
    private double humidity;
    private String skyCondition;

    public WeatherStation() {
        observers = new ArrayList<>();
    }

    public void addObserver(WeatherObserver o) {
        observers.add(o);
    }

    public void removeObserver(WeatherObserver o) {
        observers.remove(o);
    }
    /**
     * Головний метод для зміни погоди.
     * Після оновлення даних автоматично викликає сповіщення.
     */
    public void setWeatherData(double temperature, double humidity, String skyCondition) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.skyCondition = skyCondition;

        System.out.println("\n>>> МЕТЕОСТАНЦІЯ ОТРИМАЛА НОВІ ДАНІ: T=" + temperature + "°C, H=" + humidity + "%, Sky=" + skyCondition);
        notifyObservers();
    }

    /**
     * Проходить по списку підписників і викликає у кожного метод update().
     * Метеостанція не знає, хто саме є підписником і що він робить.
     */
    private void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature, humidity, skyCondition);
        }
    }
}
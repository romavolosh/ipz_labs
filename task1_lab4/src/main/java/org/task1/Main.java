package org.task1;

public class Main {
    public static void main(String[] args) {
        // 1. Створення метеостанції
        WeatherStation station = new WeatherStation();

        // 2. Створення підписників
        WeatherObserver phoneApp = new WeatherApp("Олексій");
        WeatherObserver smartHome = new SmartHomeSystem();
        WeatherObserver logger = new WeatherArchive();

        // 3. Реєстрація підписників
        station.addObserver(phoneApp);
        station.addObserver(smartHome);
        station.addObserver(logger);

        // 4. Симуляція зміни погоди

        // Сценарій 1: Сонячно і тепло
        station.setWeatherData(26.5, 45.0, "Sunny");

        // Сценарій 2: Пішов дощ і похолодало
        station.setWeatherData(15.0, 80.0, "Rain");

        // 5. Динамічне видалення підписника
        System.out.println("\n--- Видаляємо SmartHome з підписки ---");
        station.removeObserver(smartHome);

        // Сценарій 3: Хмарно (SmartHome більше не отримає повідомлення)
        station.setWeatherData(20.0, 60.0, "Cloudy");
    }
}
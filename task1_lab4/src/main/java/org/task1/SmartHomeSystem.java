package org.task1;

public class SmartHomeSystem implements WeatherObserver {

    @Override
    public void update(double temperature, double humidity, String skyCondition) {
        System.out.print("[SmartHome] Аналіз даних... ");

        if (temperature > 25) {
            System.out.println("Занадто жарко! Вмикаю кондиціонер.");
        } else if (temperature < 18) {
            System.out.println("Холодно! Вмикаю опалення.");
        } else {
            System.out.println("Температура комфортна. Клімат-контроль в режимі очікування.");
        }

        if (skyCondition.equalsIgnoreCase("Rain")) {
            System.out.println("[SmartHome] Увага! Йде дощ. Закриваю вікна.");
        }
    }
}
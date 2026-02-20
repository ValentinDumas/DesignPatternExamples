package com.craftagents.observer.observer;

import com.craftagents.observer.display.DisplayElement;
import com.craftagents.observer.subject.WeatherStation;

public class CurrentConditionsDisplay implements Observer, DisplayElement {

    private float temperature = 0;
    private float humidity = 0;
    private float pressure = 0;

    private WeatherStation weatherStation;

    public CurrentConditionsDisplay(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
        this.weatherStation.registerObserver(this);
    }

    @Override
    public void display() {
//        System.out.printf("Current conditions: Temperature: %.2f°C - Humidity: %.2f%% - Pressure: %.3fkPa"
//                temperature, humidity, pressure);
        System.out.println("Current conditions: Temperature: " + this.temperature + "°C - Humidity: " + humidity + "% - Pressure: " + pressure + "kPa");
    }

    @Override
    public void update() {
        this.temperature = weatherStation.getTemperature();
        this.humidity = weatherStation.getHumidity();
        this.pressure = weatherStation.getPressure();
        display(); // can be improved
    }
}

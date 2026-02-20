package com.craftagents.observer.observer;

import com.craftagents.observer.display.DisplayElement;
import com.craftagents.observer.subject.WeatherStation;

public class ForecastDisplay implements Observer, DisplayElement {

    private float currentPressure = 29.92f;
    private float lastPressure;

    private WeatherStation weatherStation;

    public ForecastDisplay(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
        this.weatherStation.registerObserver(this);
    }

    @Override
    public void display() {
        System.out.println("Forecast: more of the same...Last pressure is " + lastPressure + ". Current pressure is: " + currentPressure);
    }

    @Override
    public void update() {
        lastPressure = currentPressure;
        currentPressure = weatherStation.getPressure();
        display();
    }
}

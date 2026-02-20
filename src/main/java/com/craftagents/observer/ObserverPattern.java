package com.craftagents.observer;

import com.craftagents.contract.DesignPattern;
import com.craftagents.observer.observer.CurrentConditionsDisplay;
import com.craftagents.observer.observer.ForecastDisplay;
import com.craftagents.observer.observer.HeatIndexDisplay;
import com.craftagents.observer.subject.WeatherStation;

public class ObserverPattern implements DesignPattern {
    public void execute() {
        // Subjects
        WeatherStation weatherStation = new WeatherStation();

        // Observers
        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay(weatherStation);
        HeatIndexDisplay heatIndexDisplay = new HeatIndexDisplay(weatherStation);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherStation);

        // Subject data change -> notify registered observers
        weatherStation.setMeasurements(80, 65, 1.021f); // --> update observers
    }
}

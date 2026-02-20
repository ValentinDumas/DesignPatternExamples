package com.craftagents.observer.observer;

import com.craftagents.observer.display.DisplayElement;
import com.craftagents.observer.subject.WeatherStation;

public class HeatIndexDisplay implements Observer, DisplayElement {

    private double heatIndex;

    private WeatherStation weatherStation;

    public HeatIndexDisplay(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
        this.weatherStation.registerObserver(this);
    }

    @Override

    public void display() {
        System.out.println("Heat index is " + heatIndex);
    }

    @Override
    public void update() {
        heatIndex = calculateHeatIndex(weatherStation.getTemperature(), weatherStation.getHumidity());
        display(); // can be improved
    }

    private double calculateHeatIndex(float temperature, float humidity) {
        double RH = humidity;
        double RH2 = RH * humidity;
        double RH3 = RH2 * humidity;
        double T = temperature;
        double T2 = T * temperature;
        double T3 = T2 * temperature;
        return (16.923 + 1.85212 * 0.1 * T + 5.37941 * RH - 1.00254 * 0.01 *
                T * RH + 9.41695 * 0.001 * T2 + 7.28898 * 0.001 * RH2 + 3.45372 *
                0.0001 * T2 * RH - 8.14971 * 0.0001 * T * RH2 + 1.02102 * 0.00001 * T2 *
                RH2 - 3.8646 * 0.00001 * T3 + 2.91583 * 0.00001 * RH3 + 1.42721 * 0.000001
                * T3 * RH + 1.97483 * 0.0000001 * T * RH3 - 2.18429 * 0.00000001 * T3 * RH2
                + 8.43296 * 0.0000000001 * T2 * RH3 - 4.81975 * 0.00000000001 * T3 * RH3);
    }


}

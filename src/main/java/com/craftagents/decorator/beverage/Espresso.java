package com.craftagents.decorator.beverage;

public class Espresso extends Beverage {
    public Espresso() {
        description = "Expresso Coffee";
    }

    public double cost() {
        return 1.99;
    }
}

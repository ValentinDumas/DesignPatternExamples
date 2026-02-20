package com.craftagents.decorator.condiment;

import com.craftagents.decorator.beverage.Beverage;

public class Milk extends CondimentDecorator {
    public Milk(Beverage beverage) {
        this.beverage = beverage;
    }

    public double cost() {
        return (beverage.cost() + 0.10) + (beverage.getSize().ordinal() * 0.05);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }
}

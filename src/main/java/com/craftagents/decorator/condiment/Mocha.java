package com.craftagents.decorator.condiment;

import com.craftagents.decorator.beverage.Beverage;

public class Mocha extends CondimentDecorator {
    public Mocha(Beverage beverage) {
        this.beverage = beverage;
    }

    public double cost() {
        return (beverage.cost() + 0.20) + (beverage.getSize().ordinal() * 0.5);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Mocha";
    }
}

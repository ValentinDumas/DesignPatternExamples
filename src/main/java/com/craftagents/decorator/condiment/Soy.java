package com.craftagents.decorator.condiment;

import com.craftagents.decorator.beverage.Beverage;

public class Soy extends CondimentDecorator {
    Soy(Beverage beverage) {
        this.beverage = beverage;
    }

    public double cost() {
        return (beverage.cost() + 0.15) + (beverage.getSize().ordinal() * 0.5);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Soy";
    }
}

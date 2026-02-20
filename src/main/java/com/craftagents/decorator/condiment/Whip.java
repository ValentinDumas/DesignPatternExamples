package com.craftagents.decorator.condiment;

import com.craftagents.decorator.beverage.Beverage;

public class Whip extends CondimentDecorator {
    public Whip(Beverage beverage) {
        this.beverage = beverage;
    }

    public double cost() {
        return (beverage.cost() + 0.10) + (beverage.getSize().ordinal() * 0.5);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whip";
    }

}

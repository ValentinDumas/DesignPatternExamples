package com.craftagents.decorator.condiment;

import com.craftagents.decorator.beverage.Beverage;

public abstract class CondimentDecorator extends Beverage {

    protected Beverage beverage;

    public abstract String getDescription(); // tagged to be redefined

    public Size getSize() {
        return beverage.getSize();
    }
}

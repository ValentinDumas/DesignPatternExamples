package com.craftagents.decorator.beverage;

public abstract class Beverage {
    protected Size size = Size.TALL;
    protected String description = "Unknown beverage";

    public abstract double cost();

    public String getDescription() {
        return description;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public enum Size {
        TALL, GRANDE, VENTI
    }
}

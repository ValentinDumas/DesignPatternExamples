package com.craftagents.singleton;

public enum ChocolateBoiler {
    INSTANCE;

    private boolean empty = true;
    private boolean boiled = false;


    public void fill() {
        if (isEmpty()) {
            empty = false;
            boiled = false;
            // fill the boiler
        }
    }

    public void drain() {
        if (!isEmpty() && isBoiled()) {
            // drain boiled milk and chocolate
            empty = true;
        }
    }

    public void boil() {
        if (!isEmpty() && !isBoiled()) {
            // bring the contents to a boil
            boiled = true;
        }
    }

    private boolean isEmpty() {
        return empty;
    }

    private boolean isBoiled() {
        return boiled;
    }

};

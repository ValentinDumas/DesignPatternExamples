package com.craftagents.state.states;

public interface State {
    abstract void insertQuarter();

    abstract void ejectQuarter();

    abstract void turnCrank();

    abstract void dispense();

    default void refill() {
        System.out.println("Can't refill gumballs while in state: " + this.getClass().getSimpleName());
    }
}

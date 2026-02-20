package com.craftagents.state.states;

public class WinnerState implements State {

    private static final long serialVersionUID = 2L;
    transient GumballMachine gumballMachine;

    public WinnerState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("Error...");
    }

    @Override
    public void ejectQuarter() {
        System.out.println("Error...");
    }

    @Override
    public void turnCrank() {
        System.out.println("Error...");
    }

    @Override
    public void dispense() {
        gumballMachine.releaseBall();
        if (gumballMachine.getGumballCount() <= 0) {
            gumballMachine.setState(gumballMachine.getSoldOutState());
            return;
        }

        gumballMachine.releaseBall();
        System.out.println("YOU'RE A WINNER! You got two gumballs for your quarter");
        if (gumballMachine.getGumballCount() <= 0) {
            System.out.println("Oops, out of gumballs!");
            gumballMachine.setState(gumballMachine.getSoldOutState());
            return;
        }

        gumballMachine.setState(gumballMachine.getNoQuarterState());
    }
}

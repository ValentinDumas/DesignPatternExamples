package com.craftagents.state.states;

public class GumballMachine {
    private State soldOutState;
    private State noQuarterState;
    private State hasQuarterState;
    private State soldState;
    private State winnerState;

    private State state;
    private int gumballCount = 0;

    public GumballMachine(int gumballCount) {
        soldOutState = new SoldOutState(this);
        noQuarterState = new NoQuarterState(this);
        hasQuarterState = new HasQuarterState(this);
        soldState = new SoldState(this);
        winnerState = new WinnerState(this);

        this.gumballCount = gumballCount;
        if (gumballCount > 0) {
            state = noQuarterState;
        } else {
            state = soldOutState; // in constructor to avoid the "sold out" at each beginning.
        }
    }

    void setState(State state) {
        this.state = state;
    }


    // Actions ___

    public void insertQuarter() {
        state.insertQuarter();
    }

    public void ejectQuarter() {
        state.ejectQuarter();
    }

    public void turnCrank() {
        state.turnCrank();
        state.dispense();
    }

    void releaseBall() {
        System.out.println("A gumball comes rolling out the slot...");
        if (gumballCount > 0) {
            gumballCount = gumballCount - 1;
        }
    }


    // getters and setters for states ___

    public State getSoldOutState() {
        return soldOutState;
    }

    public State getNoQuarterState() {
        return noQuarterState;
    }

    public State getHasQuarterState() {
        return hasQuarterState;
    }

    public State getSoldState() {
        return soldState;
    }

//    public State getState() {
//        return state;
//    }

    public int getGumballCount() {
        return gumballCount;
    }


    public State getWinnerState() {
        return winnerState;
    }

    public void refill(int refillCount) {
        this.gumballCount += refillCount;
        System.out.println("The gumball machine was just refilled; its new count is: " + this.gumballCount);
        state.refill();
    }
}

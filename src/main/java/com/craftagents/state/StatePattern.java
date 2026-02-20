package com.craftagents.state;

import com.craftagents.contract.DesignPattern;
import com.craftagents.state.states.GumballMachine;

public class StatePattern implements DesignPattern {
    private static void tryRefillFeature(GumballMachine gumballMachine) {
//        gumballMachine.refill(5);

        gumballMachine.insertQuarter();
        gumballMachine.turnCrank();
        gumballMachine.insertQuarter();
        gumballMachine.turnCrank();
        gumballMachine.insertQuarter();
        gumballMachine.turnCrank();
        gumballMachine.insertQuarter();
        gumballMachine.turnCrank();

        gumballMachine.refill(5);
    }

    @Override
    public void execute() {
        GumballMachine gumballMachine = new GumballMachine(5);
        gumballMachine.insertQuarter();
        gumballMachine.insertQuarter(); // error
        gumballMachine.ejectQuarter();
        gumballMachine.ejectQuarter();
        gumballMachine.insertQuarter();
        gumballMachine.turnCrank();

        tryRefillFeature(gumballMachine);

        System.out.println("Remaining gum balls: " + gumballMachine.getGumballCount());
    }
}

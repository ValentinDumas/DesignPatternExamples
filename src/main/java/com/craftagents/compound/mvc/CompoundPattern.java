package com.craftagents.compound.mvc;

import com.craftagents.contract.DesignPattern;

public class CompoundPattern implements DesignPattern {
    @Override
    public void execute() {
        DuckSimulator simulator = new DuckSimulator();
        AbstractDuckFactory duckFactory = new CountingDuckFactory();
        simulator.simulate(duckFactory);
    }
}

package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.ducks.*;

public class CountingDuckFactory extends AbstractDuckFactory {
    @Override
    protected Quackable createMallardDuck() {
        return new QuackCounter(new MallardDuck());
    }

    @Override
    protected Quackable createRedheadDuck() {
        return new QuackCounter(new RedheadDuck());
    }

    @Override
    protected Quackable createDuckCall() {
        return new QuackCounter(new DuckCall());
    }

    @Override
    protected Quackable createRubberDuck() {
        return new QuackCounter(new RubberDuck());
    }
}

package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.ducks.*;

public class DuckFactory extends AbstractDuckFactory {
    @Override
    protected Quackable createMallardDuck() {
        return new MallardDuck();
    }

    @Override
    protected Quackable createRedheadDuck() {
        return new RedheadDuck();
    }

    @Override
    protected Quackable createDuckCall() {
        return new DuckCall();
    }

    @Override
    protected Quackable createRubberDuck() {
        return new RubberDuck();
    }
}

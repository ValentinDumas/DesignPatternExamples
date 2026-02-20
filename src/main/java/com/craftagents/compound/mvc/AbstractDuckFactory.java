package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.ducks.Quackable;

public abstract class AbstractDuckFactory {

    protected abstract Quackable createMallardDuck();

    protected abstract Quackable createRedheadDuck();

    protected abstract Quackable createDuckCall();

    protected abstract Quackable createRubberDuck();
}

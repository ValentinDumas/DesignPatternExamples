package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.ducks.Quackable;

public class QuackCounter implements Quackable {

    static int numberOfQuacks;
    Quackable duck;

    public QuackCounter(Quackable duck) {
        this.duck = duck;
    }

    public static int getNumberOfQuacks() {
        return numberOfQuacks;
    }

    @Override
    public void quack() {
        duck.quack();
        numberOfQuacks++;
    }
}

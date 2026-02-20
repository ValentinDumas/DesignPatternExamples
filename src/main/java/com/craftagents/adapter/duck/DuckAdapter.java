package com.craftagents.adapter.duck;

public class DuckAdapter implements Turkey /* TARGET */ { // cause we are adapting Turkey to Duck
    // can hold one or more Target (ex: implements Turkey, Mammal, etc...)

    Duck duck; /* Adaptee */
    // IMPORTANT: can use composition on one or more Adaptee(s)

    public DuckAdapter(Duck duck) {
        this.duck = duck;
    }

    @Override
    public void gobble() {
        duck.quack();
    }

    @Override
    public void fly() {
        duck.fly();
    }
}

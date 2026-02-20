package com.craftagents.singleton;

import com.craftagents.contract.DesignPattern;

public class SingletonPattern implements DesignPattern {

    @Override
    public void execute() {
        Singleton firstInstance = Singleton.getInstance();
        Singleton sameInstance = Singleton.getInstance();
        System.out.println(sameInstance.equals(firstInstance));

        var firstBoiler = ChocolateBoiler.INSTANCE;
        var sameBoiler = ChocolateBoiler.INSTANCE;
        System.out.println(sameBoiler.equals(firstBoiler));
    }
}

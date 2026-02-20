package com.craftagents.templatemethod;

import com.craftagents.contract.DesignPattern;

public class TemplateMethodPattern implements DesignPattern {
//    1. generalize algorithm for some common classes
//    2. relies on subclass for some steps

    @Override
    public void execute() {
        Coffee coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("--------------");

        Tea tea = new Tea();
        tea.prepareRecipe();

        System.out.println("--------------");

        CoffeeWithHook coffeeWithHook = new CoffeeWithHook();
        coffeeWithHook.prepareRecipe();
    }
}

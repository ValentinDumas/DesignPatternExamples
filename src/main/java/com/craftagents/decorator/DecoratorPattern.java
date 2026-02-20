package com.craftagents.decorator;

import com.craftagents.contract.DesignPattern;
import com.craftagents.decorator.beverage.Beverage;
import com.craftagents.decorator.beverage.DarkRoast;
import com.craftagents.decorator.beverage.Espresso;
import com.craftagents.decorator.condiment.Milk;
import com.craftagents.decorator.condiment.Mocha;
import com.craftagents.decorator.condiment.Whip;

public class DecoratorPattern implements DesignPattern {
    public void execute() {
        Beverage espresso = new Espresso();
        System.out.println(espresso.getDescription() + " costs " + espresso.cost());

        Beverage mix = new Whip(new Mocha(new Milk(new Espresso())));
        System.out.println(mix.getDescription() + " costs " + mix.cost());

        Beverage bialettiCoffee = new DarkRoast();
        bialettiCoffee = new Milk(bialettiCoffee);
        bialettiCoffee = new Mocha(bialettiCoffee);
        System.out.println("[" + bialettiCoffee.getSize() + "]" + bialettiCoffee.getDescription() + " costs " + bialettiCoffee.cost());
        Beverage bialettiCoffeeGrande = new DarkRoast();
        bialettiCoffeeGrande.setSize(Beverage.Size.GRANDE);
        bialettiCoffeeGrande = new Milk(bialettiCoffeeGrande);
        bialettiCoffeeGrande = new Mocha(bialettiCoffeeGrande);
        System.out.println("[" + bialettiCoffeeGrande.getSize() + "]" + bialettiCoffeeGrande.getDescription() + " costs " + bialettiCoffeeGrande.cost());
    }
}

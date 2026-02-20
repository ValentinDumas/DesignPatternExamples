package com.craftagents.factory;


import com.craftagents.contract.DesignPattern;
import com.craftagents.factory.pizza.Pizza;
import com.craftagents.factory.pizza.PizzaType;
import com.craftagents.factory.store.ChicagoPizzaStore;
import com.craftagents.factory.store.NYPizzaStore;
import com.craftagents.factory.store.PizzaStore;

public class FactoryPattern implements DesignPattern {

    @Override
    public void execute() {
        PizzaStore NYStore = new NYPizzaStore();
        PizzaStore ChicagoStore = new ChicagoPizzaStore();

        Pizza pizza1 = NYStore.orderPizza(PizzaType.CHEESE);
        System.out.println("You ordered a " + pizza1.getName() + "\n");

        Pizza pizza2 = ChicagoStore.orderPizza(PizzaType.CHEESE);
        System.out.println("You ordered a " + pizza2.getName() + "\n");
    }
}

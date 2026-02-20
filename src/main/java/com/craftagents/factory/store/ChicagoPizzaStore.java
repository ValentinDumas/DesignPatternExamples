package com.craftagents.factory.store;

import com.craftagents.factory.pizza.Pizza;
import com.craftagents.factory.pizza.PizzaType;
import com.craftagents.factory.pizza.chicago.ChicagoStyleCheesePizza;

public class ChicagoPizzaStore extends PizzaStore {
    @Override
    protected Pizza createPizza(PizzaType type) {
        if (type.equals(PizzaType.CHEESE)) {
            return new ChicagoStyleCheesePizza();
        }
        return null;
    }
}

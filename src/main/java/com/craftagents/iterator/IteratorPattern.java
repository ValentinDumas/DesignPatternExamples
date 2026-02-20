package com.craftagents.iterator;

import com.craftagents.contract.DesignPattern;

public class IteratorPattern implements DesignPattern {
    @Override
    public void execute() {
        PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
        DinerMenu dinerMenu = new DinerMenu();
        Waitress waitress = new Waitress(pancakeHouseMenu, dinerMenu);
        waitress.printMenu();
    }
}

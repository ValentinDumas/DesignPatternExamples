package com.craftagents.templatemethod;

public abstract class CaffeineBeverage {
    protected final void prepareRecipe() { // 'final' prevents reworking algo sequence
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    // HOOK: subclasses can influence the algo, and choose to override it.
    protected boolean customerWantsCondiments() {
        return true;
    }

    protected abstract void brew();

    protected abstract void addCondiments();

    protected void boilWater() {
        System.out.println("Boil water...");
    }

    protected void pourInCup() {
        System.out.println("Pour in cup !");
    }


}

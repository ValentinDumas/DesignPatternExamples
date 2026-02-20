package com.craftagents.strategy;

import com.craftagents.contract.DesignPattern;
import com.craftagents.strategy.behavior.AxeBehavior;
import com.craftagents.strategy.behavior.KnifeBehavior;
import com.craftagents.strategy.behavior.SwordBehavior;
import com.craftagents.strategy.character.King;

public class StrategyPattern implements DesignPattern {
    public void execute() {
        King king = new King();
        king.setWeaponBehavior(new KnifeBehavior());
        king.fight();
        king.setWeaponBehavior(new AxeBehavior());
        king.fight();
        king.setWeaponBehavior(new SwordBehavior());
        king.fight();
    }
}

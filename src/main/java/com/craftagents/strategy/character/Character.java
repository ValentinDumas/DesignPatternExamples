package com.craftagents.strategy.character;

import com.craftagents.strategy.behavior.WeaponBehavior;

public abstract class Character {
    private WeaponBehavior weaponBehavior;

    public void fight() {
        weaponBehavior.useWeapon();
    }

    public void setWeaponBehavior(WeaponBehavior weaponBehavior) {
        this.weaponBehavior = weaponBehavior;
    }
}

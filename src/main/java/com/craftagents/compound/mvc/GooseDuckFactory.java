package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.ducks.Quackable;
import com.craftagents.compound.mvc.honkers.Goose;
import com.craftagents.compound.mvc.honkers.GooseAdapter;

class GooseDuckFactory extends AbstractGooseFactory { // handling adapter

    @Override
    protected Goose createGoose() {
        return new Goose();
    }

    public Quackable createGooseDuck() {
        return new GooseAdapter(createGoose());
    }
}

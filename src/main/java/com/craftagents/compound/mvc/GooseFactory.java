package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.honkers.Goose;

class GooseFactory extends AbstractGooseFactory {

    @Override
    protected Goose createGoose() {
        return new Goose();
    }
}

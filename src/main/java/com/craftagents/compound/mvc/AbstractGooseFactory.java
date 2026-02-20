package com.craftagents.compound.mvc;

import com.craftagents.compound.mvc.honkers.Goose;

public abstract class AbstractGooseFactory {
    protected abstract Goose createGoose();
}

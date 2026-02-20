package com.craftagents;

import com.craftagents.adapter.AdapterPattern;
import com.craftagents.command.CommandPattern;
import com.craftagents.composite.CompositePattern;
import com.craftagents.compound.mvc.CompoundPattern;
import com.craftagents.decorator.DecoratorPattern;
import com.craftagents.facade.FacadePattern;
import com.craftagents.factory.FactoryPattern;
import com.craftagents.iterator.IteratorPattern;
import com.craftagents.observer.ObserverPattern;
import com.craftagents.proxy.ProxyPattern;
import com.craftagents.singleton.SingletonPattern;
import com.craftagents.state.StatePattern;
import com.craftagents.strategy.StrategyPattern;
import com.craftagents.templatemethod.TemplateMethodPattern;

public class Main {
    public static void main(String[] args) {
        new StrategyPattern().execute();
        new ObserverPattern().execute();
        new DecoratorPattern().execute();
        new FactoryPattern().execute();
        new SingletonPattern().execute();
        new CommandPattern().execute();
        new AdapterPattern().execute();
        new FacadePattern().execute();
        new TemplateMethodPattern().execute();
        new IteratorPattern().execute();
        new CompositePattern().execute();
        new StatePattern().execute();
        new ProxyPattern().execute();
        new CompoundPattern().execute();
    }
}

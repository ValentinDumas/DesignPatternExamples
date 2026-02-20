package com.craftagents.adapter;

import com.craftagents.adapter.duck.DuckAdapter;
import com.craftagents.adapter.duck.MallardDuck;
import com.craftagents.adapter.iterator_to_enumeration.IteratorToEnumeration;
import com.craftagents.contract.DesignPattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AdapterPattern implements DesignPattern {
    @Override
    public void execute() {
        DuckAdapter duckAdapter = new DuckAdapter(new MallardDuck());
        duckAdapter.gobble();
        duckAdapter.fly();

        // EnumerationIterator iterator = new EnumerationIterator(...);

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(List.of("titi", "toto", "tutu"));
        IteratorToEnumeration enumeration = new IteratorToEnumeration(arrayList.iterator());

        StringBuilder aggregatedContent = new StringBuilder();
        while (enumeration.hasMoreElements()) {
            Object nextElement = Objects.requireNonNullElse(enumeration.nextElement(), "");
            aggregatedContent.append(nextElement);
        }
        System.out.println(aggregatedContent);
    }
}

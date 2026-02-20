package com.craftagents.adapter.iterator_to_enumeration;

import java.util.Enumeration;
import java.util.Iterator;

public class IteratorToEnumeration implements Enumeration<Object> { // target

    Iterator<?> iterator; // adaptee (generic "?": work with any type of object)

    public IteratorToEnumeration(Iterator<?> iterator) {
        this.iterator = iterator;
    }

    @Override
    public boolean hasMoreElements() {
        return iterator.hasNext();
    }

    @Override
    public Object nextElement() {
        return iterator.next();
    }
}

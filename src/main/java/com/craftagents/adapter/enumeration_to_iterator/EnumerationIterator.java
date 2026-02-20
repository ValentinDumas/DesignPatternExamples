package com.craftagents.adapter.enumeration_to_iterator;

import java.util.Enumeration;
import java.util.Iterator;

public class EnumerationIterator implements Iterator<Object> {

    Enumeration<?> adaptee;

    public EnumerationIterator(Enumeration<?> adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public boolean hasNext() {
        return adaptee.hasMoreElements();
    }

    @Override
    public Object next() {
        return adaptee.nextElement();
    }
}

package com.craftagents.observer.subject;

import com.craftagents.observer.observer.Observer;

public interface Subject {
    void registerObserver(Observer observer);

    void removeObserver(Observer observer);

    void notifyObservers();
}

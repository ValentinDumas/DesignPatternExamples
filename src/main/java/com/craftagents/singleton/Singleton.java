package com.craftagents.singleton;

public class Singleton {
    private static Singleton uniqueInstance = new Singleton(); // thread-safe

    private Singleton() {
    }

    // synchronized can reduce by factor 100 global execution
    public static Singleton getInstance() { // synchronized only useful first pass...
        return uniqueInstance;
    }

//    private volatile static Singleton uniqueInstance;
//    private Singleton() {}
//    public static Singleton getInstance() {
//        if (uniqueInstance == null) {
//            synchronized (Singleton.class) {
//                if (uniqueInstance == null) {
//                    uniqueInstance = new Singleton();
//                }
//            }
//        }
//        return uniqueInstance;
//    }
}

package com.stock.financial.thread;

public class Singleton {

    private static Singleton singleton;


    private static Singleton singleton1 = new Singleton();

    private Singleton() {

    }

    public static Singleton getSingleton() {
        if (null == singleton) {
            synchronized (Singleton.class) {
                if (null == singleton) {
                    singleton = new Singleton();
                }
            }
        }
        return singleton;
    }

    public static Singleton getSingleton1() {
        return singleton1;
    }
}

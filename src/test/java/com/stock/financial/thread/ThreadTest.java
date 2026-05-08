package com.stock.financial.thread;

public class ThreadTest extends java.lang.Thread {
    @Override
    public void run() {
        for (int i = 1; i < 6; i++) {
            System.out.println(i);
        }
    }
}

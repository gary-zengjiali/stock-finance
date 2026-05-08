package com.stock.financial.thread;

public class RequestAdmain extends ThreadTest {

    private Object lock;

    public RequestAdmain(Object lock) {
        this.lock = lock;
    }

    @Override
    public void run() {
        try {
//            synchronized (lock) {
                System.out.println(String.format("start wait time: %s", System.currentTimeMillis()));
                lock.wait();
                System.out.println(String.format("end wait:%s", System.currentTimeMillis()));
//            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


package com.stock.financial.thread;

public class RequestUser extends ThreadTest {

    private Object lock;

    public RequestUser(Object lock) {
        this.lock = lock;
    }

    @Override
    public void run() {
        try {
//            synchronized (lock) {
            System.out.println(String.format("start notify time: %s", System.currentTimeMillis()));
            lock.wait();
            System.out.println(String.format("end notify:%s", System.currentTimeMillis()));
//            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

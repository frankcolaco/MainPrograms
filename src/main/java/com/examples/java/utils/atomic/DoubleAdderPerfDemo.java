package com.examples.java.utils.atomic;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.DoubleAdder;

public class DoubleAdderPerfDemo {

    static DoubleAdder doubleAdder = new DoubleAdder();
    static AtomicLong atomicLong = new AtomicLong();

    public static void main(String[] args) throws InterruptedException {
        withAtomicLong();
        withDoubleAdder();
    }

    static void withAtomicLong() throws InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(15);
        long start = System.currentTimeMillis();

        try {
            for (int i = 0; i < 10; i++) {
                service.submit(() -> {
                    for(int j=0;j< 1000000;j++){
                        atomicLong.incrementAndGet();
                    }
                });
            }
        } finally {
            service.shutdown();
            service.awaitTermination(1, TimeUnit.MINUTES);
        }
        long timeTaken = System.currentTimeMillis() -start;
        System.out.println("Time take by atomic long: "+ timeTaken + "MS  and count: "+atomicLong.get());
    }

    static void withDoubleAdder() throws InterruptedException{
        ExecutorService service = Executors.newFixedThreadPool(15);
        long start = System.currentTimeMillis();

        try{
            for(int i=0;i<10;i++){
                service.submit(()->{
                    for(int j=0;j<1000000;j++){
                        doubleAdder.add(1.00d);
                    }
                });
            }
        }finally {
            service.shutdown();
            service.awaitTermination(1,TimeUnit.MINUTES);
        }
        long timeTaken = System.currentTimeMillis() -start;
        System.out.println("Time taken by double adder "+timeTaken+" MS and count: "+ doubleAdder.sum());
    }
}

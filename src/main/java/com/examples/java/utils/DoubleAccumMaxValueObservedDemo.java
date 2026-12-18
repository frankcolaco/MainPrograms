package com.examples.java.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.DoubleAccumulator;
import java.util.function.DoubleBinaryOperator;

public class DoubleAccumMaxValueObservedDemo {

    public static void main(String[] args) throws InterruptedException {
        DoubleBinaryOperator binaryOperator = Math::max;
        DoubleAccumulator accumulator = new DoubleAccumulator(binaryOperator,Double.MIN_VALUE);
        ExecutorService service = Executors.newFixedThreadPool(50);

        try{
            for(int i=0;i<10000;i++){
                service.submit(()->{
                    double value = ThreadLocalRandom.current().nextDouble(1000.0);
                    accumulator.accumulate(value);
                });
            }
        }finally {
            service.shutdown();
            service.awaitTermination(1, TimeUnit.MINUTES);
        }
        System.out.println("Max value observed: "+accumulator.get());
    }

}

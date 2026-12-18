package com.examples.java.utils.atomic;

import java.util.concurrent.atomic.DoubleAccumulator;
import java.util.function.DoubleBinaryOperator;

public class DoubleAccumAddOpDemo {

    public static void main(String[] args) {
        DoubleBinaryOperator doubleBinaryOperator = (double left, double right) -> {
            System.out.println(left + " " + right);
            return left + right;
        };

        DoubleAccumulator accumulator = new DoubleAccumulator(doubleBinaryOperator, 0);

        for (int i = 0; i < 10; i++) {
            accumulator.accumulate(1);
        }
        System.out.println("Final value= "+accumulator.get());
    }
}

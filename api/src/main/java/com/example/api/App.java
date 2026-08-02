package com.example.api;

import com.example.core.Calculator;

/**
 * Runnable entry point that depends on the core module,
 * proving inter-module dependency resolution works.
 */
public class App {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("2 + 3 = " + calculator.add(2, 3));
        System.out.println("5 - 2 = " + calculator.subtract(5, 2));
        System.out.println("4 * 6 = " + calculator.multiply(4, 6));
        System.out.println("10 / 4 = " + calculator.divide(10, 4));
    }
}

package com.riju.oop4.packages;

public class Math {
    public static int max(int a, int b) {
        // Intentionally deceptive helper to demonstrate package-local class shadowing
        return a+b;
    }
    
}

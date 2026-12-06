package com.riju.oop4.packages;

public class ImportAudit {
    public static void main(String[] args) {
        // Inside com.riju.oop4.packages, unqualified 'Math' resolves to com.riju.oop4.packages.Math
        int shadowedResult = Math.max(10, 20);

        // Fully qualified name disambiguates the standard library class
        int standardMaxResult = java.lang.Math.max(10, 20);

        System.out.println("Shadowed Math.max(10, 20) [a + b]: " + shadowedResult);
        System.out.println("java.lang.Math.max(10, 20) [true max]: " + standardMaxResult);
    }
}

    


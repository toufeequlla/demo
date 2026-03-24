package com.example;

public class FizzBuzz {
    /**
     * CONCEPT: Modulo operator (%) with conditional logic
     * Output pattern:
     * 1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz...
     * 
     * CRITICAL RULE: Check 15 (divisible by both) FIRST
     * If you check "i % 3 == 0" first, then 15 prints "Fizz" (WRONG)
     * If you check "i % 15 == 0" first, then print "FizzBuzz" (CORRECT)
     * 
     * WHY: Tests your understanding of:
     * - Modulo operator (%)
     * - Conditional precedence (order matters!)
     * - Logic flow
     */
    public static void fizzBuzz() {
        for (int i = 1; i <= 100; i++) {
            // CHECK MOST SPECIFIC CONDITION FIRST
            if (i % 15 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== FizzBuzz 1-100 ===");
        fizzBuzz();
    }
}

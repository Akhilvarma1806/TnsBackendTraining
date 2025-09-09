package com.kprit.tns.backend.exceptionhandling;

public class Basictry {

	public static void main(String[] args) {
		try {
            int a = 120, b = 0;
            int result = a / b; 
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }

	}

}

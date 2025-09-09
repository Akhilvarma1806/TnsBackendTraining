package com.kprit.tns.backend.exceptionhandling;

public class Finally {

	public static void main(String[] args) {
		try {
            System.out.println("Opening book...");
            int num = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Closing book... (finally block executed)");
        }

	}

}

package com.kprit.tns.backend.exceptionhandling;

public class MultipleCatch {

	public static void main(String[] args) {
		 try {
	            int[] arr = new int[3];
	            arr[9] = 890;  // ArrayIndexOutOfBoundsException
	            int num = Integer.parseInt("abc"); // NumberFormatException
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println(" Array index out of range!");
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid number format!");
	        } catch (Exception e) {
	            System.out.println("Common Error: " + e.getMessage());
	        }

	}

}

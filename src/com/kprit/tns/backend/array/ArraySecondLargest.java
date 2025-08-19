package com.kprit.tns.backend.array;

public class ArraySecondLargest {

	public static void main(String[] args) {
		
		
		int arr[]= {21,41,24,64,43,76};
		
		int first=Integer.MIN_VALUE;int second=Integer.MIN_VALUE;
		
		for(int num:arr) {
			
			if(num>first) {
				second=first;
				first=num;
			}
			else if(num>second && num!=first) {
				second=num;
			}
		}
		System.out.println("Second largest number is: "+second);

	}

}

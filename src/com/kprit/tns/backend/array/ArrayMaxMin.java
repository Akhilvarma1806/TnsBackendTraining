package com.kprit.tns.backend.array;

public class ArrayMaxMin {

	public static void main(String[] args) {
		
		
		int []arr= {1,5,35,65,233,645};
		
		int max=arr[0];  int min=arr[0];
		
		for(int num:arr) {
			if(num>max) max=num;
			if(num<min)  min=num;
		}
                
		
		System.out.println("Maximum value   "+max);
		System.out.println("Minimum value   "+min);
	}

}

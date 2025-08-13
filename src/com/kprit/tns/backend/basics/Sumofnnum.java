package com.kprit.tns.backend.basics;
import java.util.*;
public class Sumofnnum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Number: ");
		int num=sc.nextInt();
		int sum=0;
		int i;
		for(i=0;i<=num;i++) {
			sum=sum+i;
		
		}
		System.out.print("The sum of First "+num+ " is: "+sum);

	}

}

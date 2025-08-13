package com.kprit.tns.backend.basics;
import java.util.*;
public class Multiplicationtable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Number: ");
		int num=sc.nextInt();
		int i;
		for(i=1;i<=10;i++) {
			System.out.println(+num+ " X" +i+ "="+(num*i));
		}

	}

}

package com.kprit.tns.backend.basics;

import java.util.Scanner;

public class Scannerclass {
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter your name: ");
		 String name=sc.nextLine();
		 System.out.print("Enter your Roll No: ");
		 String Roll=sc.nextLine();
		 System.out.println("Name is "+name);
		 System.out.println("Roll No:"+Roll);
	}
}

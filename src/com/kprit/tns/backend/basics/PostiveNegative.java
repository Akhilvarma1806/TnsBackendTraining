package com.kprit.tns.backend.basics;
import java.util.*;
public class PostiveNegative {
	public static void main(String[] args)
	{
	    Scanner sc=new Scanner(System.in);
	    System.out.print("Enter the number = ");
	    int num=sc.nextInt();
		if(num>0){
		 System.out.print("Number " +num+" is Positive");
		}
		else if(num<0){
		   System.out.print("Number" +num+  " is Negative");
		}
		else{
		    System.out.print("Number "+num+" is Zero");
		}
	}
}

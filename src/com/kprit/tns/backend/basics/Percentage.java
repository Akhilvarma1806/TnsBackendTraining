package com.kprit.tns.backend.basics;
import java.util.*;
public class Percentage {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
	        System.out.print("Enter percentage ");
	        int per=sc.nextInt();
	        if(per>=90){
	            System.out.print("A grade");
	        }
	        else if(89>=per && per >=80){
	            System.out.print("B grade");
	        }
	        else if(79>=per && per>=70){
	            System.out.print("C grade");
	        }
	        else{
	            System.out.print("Fail");
	        }

	}

}

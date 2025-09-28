package com.average;

import java.util.Scanner;

public class AverageImp  implements Average{
    int num1;
    int num2;
    int num3;
    int num4;
    int num5;
	@Override
	public void getAverage() {
	    
		Scanner sc = new Scanner(System.in);
		try {
	    System.out.print("Enter the first Number >>");
	    num1= sc.nextInt();
		
	    System.out.print("Enter the second Number >>");
	    num2= sc.nextInt();
		
	    System.out.print("Enter the third Number >>");
	    num3= sc.nextInt();
		
	    System.out.print("Enter the fourth Number >>");
	    num4= sc.nextInt();
		
	    System.out.print("Enter the fifth Number >>");
	    num5= sc.nextInt();
	    
	    int totalSum = num1+num2+num3+num4+num5;
	    System.out.println("Total Sum is >> " +totalSum);
		
	    int average = ( totalSum/5);
	    System.out.print("Average is >> "+average);
		}catch(Exception e) {
			
			System.out.println(">> Invalid input....enter the valid number");
		}
	    
	}
  
}

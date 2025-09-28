package com.division;

import java.util.Scanner;

public class DivisionImp implements Division {
     int num1;
     int num2;
	@Override
	public void divide() {

		try {
	Scanner	 sc = new Scanner(System.in);
		System.out.print("Enter the first Number >>");
		num1=sc.nextInt();
		
		System.out.print("Enter the second Number >>");
		num2= sc.nextInt();
		
		
		System.out.print("Division is >> "+ (num1 /num2));
		}catch(ArithmeticException e){
			System.out.println("Unable to divide by 0 ");
	
		}catch(Exception e) {
			System.out.println(">> Invalid number...enter the valid number");
		}
		
		

	
	}
	
	
	
	

}

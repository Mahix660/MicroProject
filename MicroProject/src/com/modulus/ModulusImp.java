package com.modulus;

import java.util.Scanner;

public class ModulusImp implements Modulus{
	
	int num1;
	int num2;
	
	
	
	@Override
	public void modulus() {
		Scanner sc = new Scanner(System.in);
		try {
		System.out.print("Enter the first Number >>");
		num1= sc.nextInt();
		
		System.out.print("Enter the second Number >>");
		num2 =sc.nextInt();
		
		System.out.print("Modulus is >> " + (num1%num2));
		
		}catch(ArithmeticException e){
			
			System.out.println("Unable to divide by 0");
			
		}catch(Exception e) {
			System.out.println(">>Invalid Number....enter the valid number");
		}
		
		
	}
	
	

}

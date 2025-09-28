package com.addition;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AdditionImp implements  Addition{
	private int  num1;
	private int  num2;
	
	@Override
	public void addition() {
		
		
		Scanner sc = new Scanner(System.in);
		
		try {
		System.out.print("Enter the first Number >>");
		num1 = sc.nextInt();
		
		System.out.print("Enter the second Number >>");
		num2 = sc.nextInt();
		
		System.out.print("Addition of two Number is >> "+(num1 +num2) );
	    }catch(Exception e){
		
		System.out.println(">>Invalid input...enter the valid number");
	    }
		
	}
	
	

	
	
	
	
	
	
	




	

}

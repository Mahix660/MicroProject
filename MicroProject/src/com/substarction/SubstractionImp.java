package com.substarction;

import java.util.Scanner;

public class SubstractionImp implements Substraction {

	@Override
	public void subraction() {
		
		Scanner sc = new Scanner(System.in);
		
	
		try{System.out.print("Enter the first Number >>");
		 int num1 = sc.nextInt();
		 
		 System.out.print("Enter the second Numver>>");
		 int num2 =sc.nextInt();
		 
		 System.out.print("Subraction of Two Numbers is >> " + (num1-num2));
		
	    }catch(Exception e) {
		System.out.println("Invalid input...enter the valid number");
	   }
	}


}

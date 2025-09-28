package com.multiplication;

import java.util.Scanner;

public class MultiplicationImp implements Multiplication {
     int num1;
     int num2;
	@Override
	public void multiply() {
		
		Scanner sc = new Scanner(System.in);
		try {
		System.out.print("Enter the first Number >>");
		num1 = sc.nextInt();
		
		System.out.print("Enter the second Number >> ");
		num2 =sc.nextInt();
		
		System.out.print("Multiplication of two number >> "+ (num1*num2));
		
	}catch(Exception e) {
		
		System.out.println( " >> Invalid Number...enter the valid number ");
	}
		
		
		
	}
	

}

package com.chechEvenorOdd;

import java.util.Scanner;

public class CheckImp  implements  Check{
   int num;
	@Override
	public void checkEvenorOdd() {
		Scanner sc = new Scanner(System.in);
		
		try {
		System.out.print("Enter the Number >> ");
		num=sc.nextInt();
		
		if((num % 2) ==0) {
			System.out.print("It's a Even Number...");
		}else {
			System.out.print("It's a Odd Number...");
		}
		
	}catch(Exception e) {
		System.out.println(">> Invalid input... enter the valid number");
	}
	}
	
	public static void main(String[] args) {
		CheckImp checkImp = new CheckImp();
		checkImp.checkEvenorOdd();
	}
	
	

}

package com.square;

import java.util.Scanner;

public class SquareImp  implements Square{

	int num;
	@Override
	public void getSquare() {
		Scanner sc = new Scanner(System.in);
		try {
		System.out.print("Enter the Number >> ");
		num = sc.nextInt();
		
		System.out.print("Square is >> "+(num*num));
		}catch(Exception e) {
			System.out.println(">>Invalid number...enter the valid number");
		}
		
	}
	
	
	
	

}

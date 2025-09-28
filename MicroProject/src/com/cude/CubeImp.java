package com.cude;

import java.util.Scanner;

public class CubeImp  implements Cube{

	int num;
	@Override
	public void getCube() {
		Scanner sc = new Scanner(System.in);
		
	try {
		System.out.print("Enter the Number >>");

		num = sc.nextInt();
		
		System.out.print("Cube is >>" +(num*num*num));
	}catch(Exception e) {
		System.out.println(">> Invalid number...enter the valid number");
	}
	
}
	
	
	}



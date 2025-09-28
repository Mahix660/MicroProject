package com.factor;

import java.util.Scanner;

public class FacotrImp implements Factor{
    
	int num;
	@Override
	public void getFactor() {
		
		Scanner sc = new Scanner(System.in);

		try{
		System.out.print("Enter the Number >>");
		num=sc.nextInt();
		System.out.print("Factors are>> " +" ");
		for(int i=1;i<=num;i++) {
			if((num%i )==0) {

				System.out.print( i +" ");
			}
		}
		}catch(Exception e) {
			System.out.println(">> Invalid input...enter the valid number");
				
			}

}
	
	   
	
	
	
}
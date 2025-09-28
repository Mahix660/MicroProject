package com.test;

import java.util.Scanner;

import com.addition.AdditionImp;
import com.average.AverageImp;
import com.chechEvenorOdd.CheckImp;
import com.cude.CubeImp;
import com.division.DivisionImp;
import com.factor.FacotrImp;
import com.modulus.ModulusImp;
import com.multiplication.MultiplicationImp;
import com.square.SquareImp;
import com.substarction.SubstractionImp;

public class Calculator {
	
	private int num;
    private int n;
	public  void display() {
		
		  System.out.println("Welcome to console-based application");
		    
		    System.out.println("");
		    System.out.println("1. Addition of two number");
		    System.out.println("2. Subtraction of two number");
		    System.out.println("3. Multiplication of two number");
		    System.out.println("4. Division of two number");
		    System.out.println("5. Modulus of two number");
		    System.out.println("6. Square of number");
		    System.out.println("7. Cube of number");
		    System.out.println("8. Average of numbers");
		    System.out.println("9. Factors of numbers");
		    System.out.println("10.Find out even or odd number");
		    
		    System.out.println("");

	 
	    Scanner sc = new Scanner(System.in);
	   
	  do { 
	    System.out.print("Enter Your choice - ");
	    num=sc.nextInt();
	    
	 
	    switch(num) {
	    
	    case 1: AdditionImp additionImp = new AdditionImp();
		            additionImp.addition();
		          break;
	    case 2 : SubstractionImp simp = new  SubstractionImp();
	            	simp.subraction();
	               break;
	    case 3 :  MultiplicationImp mimp = new MultiplicationImp();
		             mimp.multiply();
	               break;
	    case 4 : DivisionImp imp = new DivisionImp();
	            	imp.divide();
	              break;
	    case 5 : ModulusImp modulus = new  ModulusImp();
		            modulus.modulus(); 
		          break;
	    case 6 : SquareImp squ = new SquareImp();
		            squ.getSquare();
		           break;
	    case 7 : CubeImp cubeImp = new CubeImp();
	              	cubeImp.getCube();
		          break;
	    case 8 : AverageImp Imp = new AverageImp();
	                 Imp.getAverage();
	                break;
	    case 9 :  FacotrImp FImp = new FacotrImp();;
		             FImp.getFactor();
		             break;
	    case 10 : CheckImp checkImp = new CheckImp();
		            checkImp.checkEvenorOdd();   
		            break;
		 default : System.out.println("Sorry...Invalid choice");
		             
	    }
	    
	    System.out.println("");
	    System.out.println("");
	    System.out.println("Want to contiune...than press 1");  
	    System.out.println("Want to Exit...than press 0");
	    n = sc.nextInt();
	    System.out.println("");
	    System.out.println("");
	    
	  }while(n==1);
	    
	  System.out.println("ThankYou...You are exist from application !");
		

	}
	
	


}

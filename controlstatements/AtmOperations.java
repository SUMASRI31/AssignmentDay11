package com.codegnan.controlstatements;

import java.util.Scanner;

public class AtmOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		double balance = 50000;
		int pin;
		int enteredpin;
		System.out.println("enter pin");
		enteredpin=scanner.nextInt();
		if(enteredpin!=pin) {
		System.out.println("invalid pin");
		return;
		}
		int choice; 
		do {
			System.out.println("==============================");
			System.out.println("=========ATM Menu============");
			System.out.println("=========deposit==========");
			System.out.println("===========check balance===========");
			System.out.println("===========withdraw==========");
			System.out.println("============exit============");
			System.out.println("Enter your choice");
			choice=scanner.nextInt();
			case1:
				System.out.println("Enter Deposit Amount:");
			   double depositAmount=scanner.nextDouble();
			   if(depositAmount%100!=0) {
				   System.out.println("please deposit multiples of 100s" + " like[700,1000,2000]");
				   }
		       else {
		    	   if(depositAmount<500);{
		    		   System.out.println("please enter more than 500");
		    		   }
		    	   else {
		    		   balance+=depositAmount;	    
		    		   System.out.println("deposited: "+depositAmount+ "Amount successfully.new balance :"+balance);
			 }
		       }
			break;
		
			 
				 case2:
					 System.out.println("Enter withdrawAmount:");
				 double withdrawAmount=scanner.nextDouble();
				 if(withdrawAmount%100!=0) {
					 System.out.println("please withdraw multiples of 100s like 700,900,2000");
				 }
				 else {
					 if(withdrawAmount<500);
					 System.out.println("enter more than 500");
				 }
				 else {
					 if(withdrawAmount>balance) {
						 System.out.println("Insufficient Funds");
					 }
					 else {
						 balance-= withdrawAmount;
						 System.out.println("Amount withdrawn successfully " +withdrawAmount+" New Balance" +balance);
					 }
				 }
				 break;
				 case 3:
					 System.out.println("your account balance is:" + balance);
					 
					 
		
						 
					 
					 
				 
				 
				 
			 }
			 
			
			
			}
			
			
					
		}
		

	}

}

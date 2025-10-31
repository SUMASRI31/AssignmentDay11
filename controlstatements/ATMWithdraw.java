package com.codegnan.controlstatements;
import java.util.Scanner;
public class ATMWithdraw {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double balance = 10000;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the withdraw Amount");
		double withdrawAmount = sc.nextDouble();
		
		if(withdrawAmount <= balance);
		balance -=withdrawAmount;
		System.out.println("Withdrawal Successfull . Remaining balance is" +balance);
		System.out.println("insufficient Withdrawal");
		sc.close();
		
		

	}

}

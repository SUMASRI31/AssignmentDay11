package com.codegnan.controlstatements;

import java.util.Scanner;

public class SingleDigitReducer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int num = sc.nextInt();
		while(num>=10) {       //if number has more than one digit
			int digitSum=0;   //variable to store the sum of digits for this round
			while(num>0) {    // extract and sum all digits of the current number
				int LastDigit = num % 10;    //get the last digit
				digitSum +=LastDigit;   //add it to the running total
				num = num / 10;   //remove last digit
			}
			//after summing all the digits,set numbers to the new sum
			//and repeat if it still has more than one digit
			num = digitSum;
		}
		System.out.println(num);
		
				
				
			}
			
		
	

	}



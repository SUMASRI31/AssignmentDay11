package com.codegnan.pattern;

public class ButterflyPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int rows = 5;
		//upper part of the butterfly pattern(expanding wings)
		for(int i=1;i<=rows;i++) {    //outer for loop(controls the current statement)
			//inner for loop 1:print star as a left wing
			for(int j=1;j<=i;j++) {
				System.out.print("*");
				
				
			}
			//inner for loop 2: print spaces in middle gap.
			//the number spaces decreases as 1 increases.
			//formula = 2*(rows-i);
			int spaces=2*(rows-i);
			for(int k=1;k<=spaces;k++) {
				System.out.print(" ");
			}
				//inner loop for 3 print stars as right wing
				for(int a=1;a<=i;a++) {
				System.out.print("*");
			}
			System.out.println();
			
		}
		//lower pattern of butterfly pattern
		for(int i=rows-1;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");;
				
			}
			int spaces =2*(rows-i);
			for(int k=1;k<=spaces;k++) {
				System.out.print(" ");
			}
			for(int a=1;a<=i;a++) {
				System.out.print("*");
			}
			System.out.println();
		}


		

	}
}



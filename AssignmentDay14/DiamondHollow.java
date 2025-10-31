package com.codegnan.AssignmentDay14;

public class DiamondHollow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	
		        int n = 6; // Number of rows for the upper half

		        // Upper half
		        for (int i = 1; i <= n; i++) {
		            // Print leading spaces
		            for (int j = 1; j <= n - i; j++) {
		                System.out.print(" ");
		            }

		            // Print stars and inner spaces
		            for (int j = 1; j <= i; j++) {
		                if (j == 1 || j == i) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }
		                if (j < i) System.out.print(" "); // Space between stars
		            }

		            System.out.println();
		        }

		        // Lower half
		        for (int i = n - 1; i >= 1; i--) {
		            // Print leading spaces
		            for (int j = 1; j <= n - i; j++) {
		                System.out.print(" ");
		            }

		            // Print stars and inner spaces
		            for (int j = 1; j <= i; j++) {
		                if (j == 1 || j == i) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }
		                if (j < i) System.out.print(" "); // Space between stars
		            }

		            System.out.println();
		        }
	}
}
		

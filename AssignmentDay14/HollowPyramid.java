package com.codegnan.AssignmentDay14;

public class HollowPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int rows = 5; // Number of pyramid rows

		        for (int i = 1; i <= rows; i++) {
		            // Print leading spaces
		            for (int j = 1; j <= rows - i; j++) {
		                System.out.print("  "); // Two spaces for alignment
		            }

		            // Print stars and inner spaces
		            for (int j = 1; j <= 2 * i - 1; j++) {
		                if (i == rows || j == 1 || j == 2 * i - 1) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }
		            }

		            System.out.println();
		        }
		    
		


	}

}

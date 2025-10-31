package com.codegnan.AssignmentDay14;

public class SquareHollow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int size = 5; // Size of the square

		        for (int i = 1; i <= size; i++) {
		            for (int j = 1; j <= size; j++) {
		                // Print star at borders, space inside
		                if (i == 1 || i == size || j == 1 || j == size) {
		                    System.out.print("* ");
		                } else {
		                    System.out.print("  "); // space inside
		                }
		            }
		            System.out.println(); // Move to next line
		        }
		    
		


	}

}

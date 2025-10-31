package com.codegnan.assignmentday13;

public class Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int rows = 4;

		        for (int i = 0; i < rows; i++) {
		            // Print leading spaces
		            for (int j = 0; j < i; j++) {
		                System.out.print("  "); // two spaces
		            }

		            // Print stars
		            for (int k = 0; k < rows - i; k++) {
		                System.out.print("* ");
		            }

		            // Move to next line
		            System.out.println();
		        }
		    }
		


	}



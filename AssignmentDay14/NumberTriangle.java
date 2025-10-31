package com.codegnan.AssignmentDay14;

public class NumberTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   
		        int rows = 6;

		        for (int i = 1; i <= rows; i++) {
		            // Print leading spaces
		            for (int j = 1; j <= rows - i; j++) {
		                System.out.print(" ");
		            }

		            // Print numbers
		            for (int j = 1; j <= i; j++) {
		                System.out.print(i + " ");
		            }

		            System.out.println();
		        }
		    }
		

	}



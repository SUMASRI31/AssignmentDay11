package com.codegnan.assignmentday13;

public class RightPascal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int rows = 4;

		        // Upper triangle
		        for (int i = 1; i <= rows; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print("* ");
		            }
		            System.out.println();
		        }

		        // Lower triangle
		        for (int i = rows - 1; i >= 1; i--) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print("* ");
		            }
		            System.out.println();
		        }
		    
		


	}

}

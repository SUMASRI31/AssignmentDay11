package com.codegnan.assignmentday13;

public class ZeroOneTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int rows = 6;

		        for (int i = 1; i <= rows; i++) {
		            for (int j = 1; j <= i; j++) {
		                // If sum of row and column is even, print 1, else 0
		                if ((i + j) % 2 == 0) {
		                    System.out.print("1 ");
		                } else {
		                    System.out.print("0 ");
		                }
		            }
		            System.out.println();
		        }
		    
		


	}

}

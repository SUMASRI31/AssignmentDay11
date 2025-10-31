package com.codegnan.assignmentday13;

public class NumericTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int rows = 6;
		        int num = 1; // Starting number

		        for (int i = 1; i <= rows; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print(num + " ");
		                num++;
		            }
		            System.out.println();
		        }
		    }
		


	}



package com.codegnan.AssignmentDay14;

public class FloydTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int rows = 5; // Number of rows
		        char ch = 'A'; // Starting character

		        for (int i = 1; i <= rows; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print(ch);
		                ch++;
		            }
		            System.out.println();
		        }
		    }
		


	

}

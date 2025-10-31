package com.codegnan.AssignmentDay14;

public class SquarePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int size = 4; // Size of the square
		        char ch = 'A'; // Starting character

		        for (int i = 1; i <= size; i++) {
		            for (int j = 1; j <= size; j++) {
		                System.out.print(ch);
		                ch++; // Move to next character
		            }
		            System.out.println(); // Move to next row
		        }
		    }
		


	

}

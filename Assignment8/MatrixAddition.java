package com.codegnan.Assignment8;

public class MatrixAddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int[][] A = {
		            {1, 2, 3},
		            {4, 5, 6}
		        };

		        int[][] B = {
		            {7, 8, 9},
		            {10, 11, 12}
		        };

		        int rows = A.length;
		        int cols = A[0].length;
		        int[][] sum = new int[rows][cols];

		        // Add the two matrices
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                sum[i][j] = A[i][j] + B[i][j];
		            }
		        }

		        // Display result
		        System.out.println("Sum of the two matrices:");
		        for (int[] row : sum) {
		            for (int val : row) {
		                System.out.print(val + " ");
		            }
		            System.out.println();
		        }
		    }
		
	}



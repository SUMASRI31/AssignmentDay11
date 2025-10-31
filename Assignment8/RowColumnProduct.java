package com.codegnan.Assignment8;
import java.util.Scanner;
public class RowColumnProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();

		        System.out.print("Enter number of columns: ");
		        int cols = sc.nextInt();

		        int[][] matrix = new int[rows][cols];

		        // Input matrix elements
		        System.out.println("\nEnter elements of the matrix:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                matrix[i][j] = sc.nextInt();
		            }
		        }

		        // Row-wise product
		        int[] rowProduct = new int[rows];
		        for (int i = 0; i < rows; i++) {
		            rowProduct[i] = 1;
		            for (int j = 0; j < cols; j++) {
		                rowProduct[i] *= matrix[i][j];
		            }
		        }

		        // Column-wise product
		        int[] colProduct = new int[cols];
		        for (int j = 0; j < cols; j++) {
		            colProduct[j] = 1;
		            for (int i = 0; i < rows; i++) {
		                colProduct[j] *= matrix[i][j];
		            }
		        }

		        // Display results
		        System.out.println("\nMatrix:");
		        for (int[] row : matrix) {
		            for (int val : row) {
		                System.out.print(val + " ");
		            }
		            System.out.println();
		        }

		        System.out.println("\nRow-wise Product:");
		        for (int i = 0; i < rows; i++) {
		            System.out.println("Row " + (i + 1) + " = " + rowProduct[i]);
		        }

		        System.out.println("\nColumn-wise Product:");
		        for (int j = 0; j < cols; j++) {
		            System.out.println("Column " + (j + 1) + " = " + colProduct[j]);
		        }

		        sc.close();
		    }
		


	}



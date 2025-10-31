package com.codegnan.Assignment8;

import java.util.Scanner;

public class PrintTwoDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int rows = sc.nextInt();
		System.out.println("Enter rows");
		int columns = sc.nextInt();
		System.out.println("Enter columns");
		int [][]a = new int [rows][columns];
		for(int i = 0;i < rows;i++ ) {
		for(int j = 0; j <columns;j++) {
			a[i][j]=sc.nextInt();
		}
			
		}
		for(int i = 0; i < a.length ; i++) {
			for(int j = 0 ;j <a[i].length;j++) {
				System.out.print(a[i][j] + " ");
				
			}
			System.out.println();
		}
				
			
		
		
		
		

	}

}

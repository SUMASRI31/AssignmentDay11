package com.codegnan.Assignment8;

import java.util.Scanner;

public class ColumnWiseSum {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows");
		int rows = sc.nextInt();
		System.out.println("Enter columns");
		int columns = sc.nextInt();
		int[][] a= new int[rows][columns];
		for(int i = 0;i<rows;i++) {
		for(int j=0;j<columns;j++) {
			a[i][j] = sc.nextInt();
			
		}
			
		}
		for(int i = 0;i<a.length;i++) {
			int sumofcolumns = 0;
			
			for(int j = 0;j<a[i].length;j++) {
				
				sumofcolumns +=a[j][i];
			}
			System.out.println(sumofcolumns);
			
		}
		
	}

}

package com.codegnan.array;

import java.util.Scanner;

public class CountGreaterThanX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int rows = sc.nextInt();
		int columns = sc.nextInt();
		int[][] arr=new int[rows][columns];
		for(int i = 0;i<rows;i++) {
			for(int j = 0;j<columns;j++) {
				arr[i][j] = sc.nextInt();
					
				}
				
			}
		int X=sc.nextInt();
		int count = 0;
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				if(arr[i][j]>X) {
					count++;
				}
			}
		}
		System.out.println(count);
		sc.close();

	}

}

package com.codegnan.assignmentday11;

import java.util.Arrays;
import java.util.Scanner;

public class ExtractingMiddleNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int[] a = new int[3];
		        int[] b = new int[3];

		        System.out.println("Enter 3 roll numbers for first group:");
		        for (int i = 0; i < 3; i++) {
		            a[i] = sc.nextInt();
		        }

		        System.out.println("Enter 3 roll numbers for second group:");
		        for (int i = 0; i < 3; i++) {
		            b[i] = sc.nextInt();
		        }

		        // Middle elements
		        int[] middle = { a[1], b[1] };

		        System.out.println("Middle roll numbers: " + Arrays.toString(middle));
		        sc.close();
		    }
		


	}



package com.codegnan.assignmentday11;

import java.util.Arrays;
import java.util.Scanner;

public class MaximumSumArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		        Scanner sc = new Scanner(System.in);

		        int[] marks = new int[3];
		        System.out.println("Enter marks of 3 tests:");
		        for (int i = 0; i < 3; i++) {
		            marks[i] = sc.nextInt();
		        }

		        // Find max of first and last
		        int max = Math.max(marks[0], marks[2]);

		        // Set all elements to max
		        for (int i = 0; i < 3; i++) {
		            marks[i] = max;
		        }

		        System.out.println("Updated marks: " + Arrays.toString(marks));
		        sc.close();
		    }
		


	}



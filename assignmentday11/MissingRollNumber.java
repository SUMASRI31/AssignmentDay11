package com.codegnan.assignmentday11;

import java.util.Arrays;
import java.util.Scanner;

public class MissingRollNumber {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);
		        
		        // Read array
		        System.out.println("Enter number of roll numbers:");
		        int n = sc.nextInt();
		        int[] arr = new int[n];
		        
		        System.out.println("Enter roll numbers:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }
		        
		        Arrays.sort(arr); // ensure sorted order
		        
		        int first = arr[0];
		        int last = arr[n - 1];
		        int totalCount = n + 1; // one missing
		        
		        int expectedSum = (totalCount * (first + last)) / 2;
		        
		        int actualSum = 0;
		        for (int num : arr) {
		            actualSum += num;
		        }
		        
		        int missing = expectedSum - actualSum;
		        
		        System.out.println("Missing number: " + missing);
		        
		        sc.close();
		    }
		


	}



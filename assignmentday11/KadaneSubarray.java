package com.codegnan.assignmentday11;

import java.util.Scanner;

public class KadaneSubarray {

	
		
		    public static int kadane(int[] arr, int L, int R) {
		        int maxSum = arr[L];
		        int currentSum = arr[L];
		        
		        for (int i = L + 1; i <= R; i++) {
		            currentSum = Math.max(arr[i], currentSum + arr[i]);
		            maxSum = Math.max(maxSum, currentSum);
		        }
		        return maxSum;
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        
		        int n = sc.nextInt();  // number of days
		        int q = sc.nextInt();  // number of queries
		        
		        int[] arr = new int[n];
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        while (q-- > 0) {
		            int L = sc.nextInt() - 1; // converting to 0-based index
		            int R = sc.nextInt() - 1;
		            
		            int result = kadane(arr, L, R);
		            System.out.println(result);
		        }
		        
		        sc.close();
		    }
		


	}



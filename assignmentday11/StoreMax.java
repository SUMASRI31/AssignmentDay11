package com.codegnan.assignmentday11;

import java.util.Arrays;
import java.util.Scanner;

public class StoreMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		        Scanner sc = new Scanner(System.in);
		        
		        int N = sc.nextInt(); // number of items
		        int Q = sc.nextInt(); // number of queries
		        
		        int[] stock = new int[N];
		        for (int i = 0; i < N; i++) {
		            stock[i] = sc.nextInt();
		        }

		        for (int q = 0; q < Q; q++) {
		            int L = sc.nextInt() - 1; // convert to 0-based
		            int R = sc.nextInt() - 1;

		            // Extract and sort the subarray
		            int[] sub = Arrays.copyOfRange(stock, L, R + 1);
		            Arrays.sort(sub);

		            // Find median (lower middle if even)
		            int len = sub.length;
		            int median = sub[(len - 1) / 2];

		            // Update all elements in range to median
		            for (int i = L; i <= R; i++) {
		                stock[i] = median;
		            }
		        }

		        // Print final stock levels
		        for (int i = 0; i < N; i++) {
		            System.out.print(stock[i]);
		            if (i < N - 1) System.out.print(" ");
		        }

		        sc.close();
		    }
		


	}



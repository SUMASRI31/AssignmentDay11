package com.codegnan.assignmentday11;

import java.util.Scanner;

public class LibraryFine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int N = sc.nextInt(); // number of books
		        int Q = sc.nextInt(); // number of queries

		        int[] fines = new int[N + 1];
		        for (int i = 1; i <= N; i++) {
		            fines[i] = sc.nextInt();
		        }

		        // Compute prefix sums
		        long[] prefix = new long[N + 1];
		        for (int i = 1; i <= N; i++) {
		            prefix[i] = prefix[i - 1] + fines[i];
		        }

		        // Process queries
		        for (int i = 0; i < Q; i++) {
		            int L = sc.nextInt();
		            int R = sc.nextInt();
		            long T = sc.nextLong();

		            long rangeSum = prefix[R] - prefix[L - 1];
		            if (rangeSum > T) rangeSum = T;

		            System.out.println(rangeSum);
		        }

		        sc.close();
		    }
		


	}



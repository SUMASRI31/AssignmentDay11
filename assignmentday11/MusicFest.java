package com.codegnan.assignmentday11;

import java.util.Scanner;

public class MusicFest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        
		        int N = sc.nextInt(); // Number of seats
		        int Q = sc.nextInt(); // Number of queries
		        
		        int[] tickets = new int[N];
		        for (int i = 0; i < N; i++) {
		            tickets[i] = sc.nextInt();
		        }

		        for (int q = 0; q < Q; q++) {
		            int L = sc.nextInt() - 1; // convert to 0-based index
		            int R = sc.nextInt() - 1;
		            int K = sc.nextInt();
		            
		            int rangeLength = R - L + 1;
		            K = K % rangeLength; // effective rotation
		            
		            if (K == 0) continue; // no rotation needed
		            
		            // Create temporary arrays
		            int[] rotated = new int[rangeLength];
		            int index = 0;
		            
		            // Copy from L+K to R
		            for (int i = L + K; i <= R; i++) {
		                rotated[index++] = tickets[i];
		            }
		            // Copy from L to L+K-1
		            for (int i = L; i < L + K; i++) {
		                rotated[index++] = tickets[i];
		            }
		            // Put rotated values back
		            for (int i = 0; i < rangeLength; i++) {
		                tickets[L + i] = rotated[i];
		            }
		        }

		        // Output final array
		        for (int i = 0; i < N; i++) {
		            System.out.print(tickets[i] + (i < N - 1 ? " " : ""));
		        }

		        sc.close();
		    }
	

	}



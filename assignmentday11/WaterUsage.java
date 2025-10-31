package com.codegnan.assignmentday11;

import java.util.Scanner;

public class WaterUsage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int N = sc.nextInt(); // number of stations
		        int Q = sc.nextInt(); // number of queries

		        int[] usage = new int[N];
		        for (int i = 0; i < N; i++) {
		            usage[i] = sc.nextInt();
		        }

		        for (int i = 0; i < Q; i++) {
		            int L = sc.nextInt() - 1; // convert to 0-based index
		            int R = sc.nextInt() - 1;
		            int X = sc.nextInt();

		            // Apply adjustment
		            for (int j = L; j <= R; j++) {
		                usage[j] += X;
		                if (usage[j] < 0) usage[j] = 0; // reset negative values
		            }
		        }

		        // Print final water usage
		        for (int i = 0; i < N; i++) {
		            System.out.print(usage[i] + (i < N - 1 ? " " : ""));
		        }

		        sc.close();
		    }
		}

		
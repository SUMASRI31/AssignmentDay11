package com.codegnan.assignmentday11;

import java.util.Scanner;

public class HighestScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        
		        System.out.println("Enter number of players:");
		        int n = sc.nextInt();
		        int[] scores = new int[n];
		        
		        System.out.println("Enter the runs scored by each player:");
		        for (int i = 0; i < n; i++) {
		            scores[i] = sc.nextInt();
		        }

		        // Initialize first and second highest
		        int first = Integer.MIN_VALUE;
		        int second = Integer.MIN_VALUE;
		        
		        for (int score : scores) {
		            if (score > first) {
		                second = first;
		                first = score;
		            } else if (score > second && score < first) {
		                second = score;
		            }
		        }

		        if (second == Integer.MIN_VALUE) {
		            System.out.println("No second highest score (all scores are same).");
		        } else {
		            System.out.println("Second highest score: " + second);
		        }

		        sc.close();
		    }
		


	}



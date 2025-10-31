package com.codegnan.assignmentday11;

import java.util.Scanner;

public class ArrayRotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter number of student IDs:");
		        int n = sc.nextInt();
		        int[] ids = new int[n];

		        System.out.println("Enter student IDs:");
		        for (int i = 0; i < n; i++) {
		            ids[i] = sc.nextInt();
		        }

		        // Perform one left rotation
		        if (n > 1) {
		            int first = ids[0];
		            for (int i = 0; i < n - 1; i++) {
		                ids[i] = ids[i + 1];
		            }
		            ids[n - 1] = first;
		        }

		        System.out.println("Rotated IDs:");
		        for (int id : ids) {
		            System.out.print(id + " ");
		        }
		        
		        sc.close();
		    }
		


	}



package com.codegnan.assignmentday11;

import java.util.Scanner;

public class CommonStart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        
		        // Input first route
		        System.out.println("Enter number of stops in first route:");
		        int n1 = sc.nextInt();
		        int[] a = new int[n1];
		        System.out.println("Enter stops for first route:");
		        for (int i = 0; i < n1; i++) {
		            a[i] = sc.nextInt();
		        }

		        // Input second route
		        System.out.println("Enter number of stops in second route:");
		        int n2 = sc.nextInt();
		        int[] b = new int[n2];
		        System.out.println("Enter stops for second route:");
		        for (int i = 0; i < n2; i++) {
		            b[i] = sc.nextInt();
		        }

		        // Check for common start or end
		        boolean result = false;
		        if (n1 > 0 && n2 > 0) {
		            if (a[0] == b[0] || a[n1 - 1] == b[n2 - 1]) {
		                result = true;
		            }
		        }

		        System.out.println(result);
		        sc.close();
		    }
		


	}



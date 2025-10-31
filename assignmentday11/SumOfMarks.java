package com.codegnan.assignmentday11;

import java.util.Scanner;

public class SumOfMarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int[] marks = new int[3];
		        System.out.println("Enter marks of 3 students:");
		        for (int i = 0; i < 3; i++) {
		            marks[i] = sc.nextInt();
		        }

		        int total = 0;
		        for (int mark : marks) {
		            total += mark;
		        }

		        System.out.println("Total marks: " + total);
		        sc.close();
		    }
		


	}



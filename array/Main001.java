package com.codegnan.array;

import java.util.Scanner;

public class Main001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int minLength = Integer.MAX_VALUE;
		int minSum=0;
		for(int i=0;i<n;i++) {
			int k = sc.nextInt();
			int currentSum=0;
			for(int j=0;j<k;j++) {
				int val=sc.nextInt();
				currentSum+=val;
			}
		if(k<minLength) {
			minLength=k;
			minSum=currentSum;
		}
		

	}
	System.out.println(minSum);
	sc.close();
	}
}



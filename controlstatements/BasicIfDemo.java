package com.codegnan.controlstatements;
import java.util.Scanner;
public class BasicIfDemo {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
				System.out.println("Enter a number");
				int num = sc.nextInt();
				if(num > 0) {
					System.out.println("The Number will be positive");
				}else {
					System.out.println("The Number will be negative");
					
					sc.close();
				} 
				System.out.println("This statement always executes"); 
		
	}

}

package com.codegnan.OOPexamples;

import java.util.Scanner;

public class Student {
	int rollNumber;
	String Name;
	public Student(int rollNumber,String Name) {
		super();
		this.rollNumber = rollNumber;
		this.Name = Name;
		
		
	}
	public void display() {
		System.out.println("RollNumber : " + rollNumber);
		System.out.println("Name : " + Name);
		
	}
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
				int rollNumber = sc.nextInt();
		System.out.println("Enter Name :");
		String Name = sc.next();
		Student s1 = new Student(rollNumber,Name);
		s1.display();
		sc.close();
		
		
		
	}
	
	

}

package com.codegnan.controlstatements;

public class SwitchExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte a = 10;
		switch(a+1) {
		case 1:
			System.out.println("1");
			break;
		case 10:
			System.out.println("10");
			break;
		case 1000:
			System.out.println("1000");
			break;
			//we have to take default value at the end of the switch statement
			//if we take byte data type we should take value less than the range like 1000
			//if we take (a+1)it is acceptable for byte.other wise it shows error
			
			
			
		}

		
	}

}

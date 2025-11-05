package com.codegnan.OOPexamples;

public class Person {

	private String name;
	private int age;
	private double height;
	
	//mutator method
	public void setName(String Nmae) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	public void setName(int age) {
		if(age>0) {
		this.age = age;
	
	}else {
		System.out.println("Age cannot be negative");
	}
	}
		public int getAge() {
			return age;
		}
		public void setHeight(double height) {
			if(height > 0) {
				this.height=height;
			
			}else {
				System.out.println("Height cannot be negative");
			}
		}

		public double getHeight() {
			return height;
		}
		
		
        
      //  operational method
    public void introduce() {
    	System.out.println("Hello,My name is :"+name+" I am "+age+" years old and "+height+" meters tall");	
    }
    public boolean isAdult() {
    	return age>18;
    }
    public void CelebrateBirthday() {
    	age++;
    	System.out.println("Happy Birthday"+name+" is now "+age+" years old");
    }
    public static String getSpecialNmae() {
    	return"homo spanies";
    }
    public final String getIdentication() {
    	return name+"  , "+age+"  years old";
    
    			
    			
    	
    }
    	
    }
         

		
			

		

	




package com.tnsif.encapsulationdemo;


class Test{
	private String name;
	private int age;
	
	public void displaydetails() {
        name="rahul";
        age=8;
        
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
	}

}
public class student{
	public static void main(String[] args) {
		Test t=new Test();
		t.displaydetails();
	}
}
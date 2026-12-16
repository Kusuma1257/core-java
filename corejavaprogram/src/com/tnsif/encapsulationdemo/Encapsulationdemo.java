package com.tnsif.encapsulationdemo;
class Demo{
	private int number;
	private String name;
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}

public class Encapsulationdemo {
	public static void main(String[] args) {
		Demo d1=new Demo();
		d1.setNumber(10);
		d1.setName("Neha");
		System.out.println(d1.getNumber());
		System.out.println(d1.getName());
		
		Demo d2=new Demo();
		d2.setNumber(20);
		d2.setName("meha");
		System.out.println(d2.getNumber());
		System.out.println(d2.getName());
		
	}

}

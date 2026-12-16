package com.tnsif.polymorphism;

class calculator {
	int add(int a,int b)
{
	return a+b;	
}
	int add(int a, int b, int c) {
		return a+b+c;
	}
	double add(double a, double b)
	{
		return a+b;
		}
	}
public class methodoverloading{
	public static void main(String[] args) {
		calculator c=new calculator();
		System.out.println("Addition1:"+c.add(1,35));
		System.out.println("Addition2:"+c.add(65,4,90));
		System.out.println("Addition3:"+c.add(55.2,27.2));
	}
}

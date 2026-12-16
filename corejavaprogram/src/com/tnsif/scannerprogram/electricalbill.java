package com.tnsif.scannerprogram;
import java.util.Scanner;
public class electricalbill {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the coustomer name");
	String name=sc.nextLine();
	System.out.println("enter units consumed");
	int units=sc.nextInt();
	double bill;
	if(units<=100) {
		bill=units*2;
	}
	else if(units<=200) {
		bill=(100*2)+(units-100)*3;
	}
	else {
		bill=(100*2)+(100*3)+(units-200)*5;
	}
	System.out.println("coustomer name: "+name);
	System.out.println("units: "+units);
	System.out.println("Bill"+bill);
	
}
}


package com.tnsif.scannerprogram;
import java.util.Scanner;

public class studentdetails {
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	System.out.println("enter student name");
	String name=sc.nextLine();
	System.out.println("enter student age");
	int age=sc.nextInt();
	System.out.println("enter student roll no");
	int rollno=sc.nextInt();
	
	System.out.println("name:"+name);
	System.out.println("age:"+age);
	System.out.println("roll no:"+rollno);
	
}

}

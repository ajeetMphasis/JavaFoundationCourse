package demo.util;

import java.util.Scanner;
/*
 * Write a program to swap two numbers without temp variable. 

   input:  x=10 & y=6 

   output: x=6 & y=10 
 */
public class Problem3 {

	public static void main(String[] args) {
		int a,b;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value of a: ");
		a=sc.nextInt();
		System.out.print("Enter the value of b: ");
		b=sc.nextInt();
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("Value of a: "+a+" Value of b: "+b);
		
		sc.close();
		

	}

}

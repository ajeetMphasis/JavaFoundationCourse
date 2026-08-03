package demo.util;

import java.util.Scanner;

/*
 * Write a program to check if a given number is odd or even. 

input: 9 

output: 9 is an odd number 

 

input: 18 

output: 18 is an even number 
 */
public class Problem11 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		if(n%2==0) {
			System.out.println("EVEN");
		}
		else {
			System.out.println("ODD");
		}
	}

}

package demo.util;

import java.util.Scanner;

/*
 * Write a program to find the largest of three numbers. 

input: x=10, y=5, z=15 

output: 15 is the largest number 
 */
public class Problem10 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		int largest=a;
		if(b>largest) {
			largest=b;
		}
		if(c>largest) {
			largest=c;
		}
		
		System.out.println("Largest among three are: "+ largest);
	}

}


package demo.util;

import java.util.Scanner;

/*
 * Write a program to check if a given number is an Armstrong number. 

hint: An Armstrong number is a number that equals the sum of its digits, each raised to the power of the number of digits. 

input: 370 

output: 370 is an armstrong number. 

 

Reason:  3^3+7^3+0^3=370. 

 

input: 123 

output: 123 is not an armstrong number. 
 */

public class Problem8 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n=sc.nextInt();
		
		int bk=n;
		int sum=0;
		while(bk!=0) {
			int r=bk%10;
			sum+=r*r*r;
			bk/=10;
		}
		if(sum==n) {
			System.out.println("Armstrong Number!");
		}
		else {
			System.out.println("Not Armstrong Number!");
		}
		

	}

}

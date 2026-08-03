package demo.util;

import java.util.Scanner;

/*
 * Write a program to find the sum of digits of a given number. 

input: 1234 

output: 10 
 */
public class Problem9 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		
		int bk=n;
		int sum=0;
		while(bk!=0) {
			int r=bk%10;
			sum+=r;
			bk/=10;
		}

		System.out.println("Sum is: "+sum);
		
	}

}

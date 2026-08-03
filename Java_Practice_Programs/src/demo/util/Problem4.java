package demo.util;


import java.util.Scanner;
/*
 * Write a program to return factorial of a given number 

   hint: n! = n(n-1)(n-2)(n-3)... 

   a) with recursion 

   b) without recursion 
 */
public class Problem4 {
//	
//	int factorial(int n) {
//		if(n<1) {
//			return 1;
//		}
//		else {
//			return factorial(n-1)*n;
//		}
//	}
	
	public static void main(String[] args) {
		
		Problem4 obj = new Problem4();
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the value: ");
		int n=sc.nextInt();
		
		//System.out.println("Factorial is: "+ obj.factorial(n));
		int result=1;
		for(int i=1;i<=n;i++) {
			result*=i;
		}
		
		System.out.println("Factorial is: "+result+ " ");

	}

}

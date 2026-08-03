package demo.util;

import java.util.Scanner;
/*
  

Write a program to print fibonacci sequence upto n'th term. 

   a) with recursion 

   b) without recursion 

   input: n, where n is int value 

   output: 1 1 2 3 5 8 13 21 ...  
   
 */

public class Problem1 {
	
//	int fibonacci(int n) {
//		if(n==1 || n==2) {
//			return 1;
//		}
//		else {
//			return fibonacci(n-1)+fibonacci(n-2);
//		}
//	}
//	
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the number of terms: ");
		int n = sc.nextInt();
		
		//Problem1 obj = new Problem1();
		
//		for(int i=1;i<=n;i++) {
//			System.out.print(obj.fibonacci(i)+" ");
//		}
//		
		int a=1,b=1;
		
		for(int i=1;i<=n;i++) {
			System.out.print(a+" ");
			int next = a+b;
			a=b;
			b=next;
			
		}
		sc.close();
	}

	

}

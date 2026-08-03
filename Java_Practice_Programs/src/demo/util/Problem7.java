package demo.util;
import java.util.Scanner;


/*
 * Write a program to check if a given number is a prime number. 
 */

public class Problem7 {
	
	boolean isPrime(int n) {
		boolean flag=true;
		for(int i=2;i<=n/2 ;i++) {
			if(n%i==0) {
				flag=false;
				return false;
			}
		}
		return flag;
		
	}
	public static void main(String[] args) {
		Problem7 obj = new Problem7();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		
		if(obj.isPrime(n)) {
			System.out.println("Prime");
		}
		else {
			System.out.println("Non-Prime");
		}

	}
	//sc.close();

}

package demo.util;
import java.util.Scanner;

/*
 * Write a program to reverse a given string without using built-in functions. 
 */
public class Problem5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	
		System.out.println("Enter the string: ");
		String s=sc.nextLine();
		
		char[] arr= s.toCharArray();
		
		int n=arr.length;
		int i=0,j=n-1;
		while(i<j) {
			char ch= arr[i];
			arr[i]=arr[j];
			arr[j]=ch;
			i++;
			j--;
		}
		
		System.out.println("Reverse string is : "+new String(arr));
		sc.close();

	}

}
